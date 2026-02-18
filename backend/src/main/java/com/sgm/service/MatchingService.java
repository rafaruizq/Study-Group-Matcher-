package com.sgm.service;

import com.sgm.dto.MatchResultDTO;
import com.sgm.entity.Availability;
import com.sgm.entity.Course;
import com.sgm.entity.Student;
import com.sgm.repository.AvailabilityRepository;
import com.sgm.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MatchingService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private AvailabilityRepository availabilityRepository;
    
    /**
     * Find matching study group members for a given student
     * @param studentId The ID of the student to find matches for
     * @return List of matched students sorted by compatibility
     */
    public List<MatchResultDTO> findMatches(Long studentId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) {
            return Collections.emptyList();
        }
        
        Student student = studentOpt.get();
        List<Student> allStudents = studentRepository.findAll();
        List<MatchResultDTO> matches = new ArrayList<>();
        
        for (Student potentialMatch : allStudents) {
            if (potentialMatch.getId().equals(studentId)) {
                continue; // Skip self
            }
            
            // Calculate common courses
            Set<Course> commonCourses = getCommonCourses(student, potentialMatch);
            if (commonCourses.isEmpty()) {
                continue; // Skip if no common courses
            }
            
            // Calculate overlapping availability
            int overlapHours = countOverlapHours(student, potentialMatch);
            
            if (overlapHours > 0) {
                MatchResultDTO match = new MatchResultDTO();
                match.setMatchedStudentId(potentialMatch.getId());
                match.setFirstName(potentialMatch.getFirstName());
                match.setLastName(potentialMatch.getLastName());
                match.setEmail(potentialMatch.getEmail());
                match.setPhoneNumber(potentialMatch.getPhoneNumber());
                match.setMajor(potentialMatch.getMajor());
                match.setCommonCourses(commonCourses.size());
                match.setOverlapHours(overlapHours);
                
                matches.add(match);
            }
        }
        
        // Sort by compatibility (common courses + overlap hours)
        matches.sort((a, b) -> {
            int scoreA = (a.getCommonCourses() * 10) + a.getOverlapHours();
            int scoreB = (b.getCommonCourses() * 10) + b.getOverlapHours();
            return Integer.compare(scoreB, scoreA);
        });
        
        return matches;
    }
    
    /**
     * Get common courses between two students
     */
    private Set<Course> getCommonCourses(Student student1, Student student2) {
        Set<Course> common = new HashSet<>(student1.getCourses());
        common.retainAll(student2.getCourses());
        return common;
    }
    
    /**
     * Count overlapping availability hours between two students
     */
    private int countOverlapHours(Student student1, Student student2) {
        List<Availability> avail1 = availabilityRepository.findByStudent(student1);
        List<Availability> avail2 = availabilityRepository.findByStudent(student2);
        
        // Create a map of available slots for each student
        Map<String, Set<Integer>> slots1 = buildAvailabilityMap(avail1);
        Map<String, Set<Integer>> slots2 = buildAvailabilityMap(avail2);
        
        int overlapCount = 0;
        
        // Find common time slots
        for (String day : slots1.keySet()) {
            if (slots2.containsKey(day)) {
                Set<Integer> intersection = new HashSet<>(slots1.get(day));
                intersection.retainAll(slots2.get(day));
                overlapCount += intersection.size();
            }
        }
        
        return overlapCount;
    }
    
    /**
     * Build a map of {day -> set of available hours}
     */
    private Map<String, Set<Integer>> buildAvailabilityMap(List<Availability> availabilities) {
        Map<String, Set<Integer>> map = new HashMap<>();
        
        for (Availability avail : availabilities) {
            if (avail.getIsAvailable()) {
                map.computeIfAbsent(avail.getDayOfWeek(), k -> new HashSet<>())
                   .add(avail.getTimeSlot());
            }
        }
        
        return map;
    }
}
