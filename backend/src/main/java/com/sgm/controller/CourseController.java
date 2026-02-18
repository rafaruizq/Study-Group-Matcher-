package com.sgm.controller;

import com.sgm.dto.CourseDTO;
import com.sgm.entity.Course;
import com.sgm.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/courses")
@CrossOrigin(origins = "*")
public class CourseController {
    
    @Autowired
    private CourseRepository courseRepository;
    
    /**
     * Get all courses
     */
    @GetMapping
    public ResponseEntity<List<CourseDTO>> getAllCourses() {
        List<Course> courses = courseRepository.findAll();
        List<CourseDTO> dtos = courses.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    /**
     * Get a course by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> getCourseById(@PathVariable Long id) {
        Optional<Course> course = courseRepository.findById(id);
        if (course.isPresent()) {
            return ResponseEntity.ok(convertToDTO(course.get()));
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Create a new course
     */
    @PostMapping
    public ResponseEntity<CourseDTO> createCourse(@RequestBody CourseDTO courseDTO) {
        Course course = convertToEntity(courseDTO);
        Course savedCourse = courseRepository.save(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(savedCourse));
    }
    
    /**
     * Update an existing course
     */
    @PutMapping("/{id}")
    public ResponseEntity<CourseDTO> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseDTO courseDTO) {
        Optional<Course> existingOpt = courseRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Course existing = existingOpt.get();
        existing.setCourseName(courseDTO.getCourseName());
        existing.setDescription(courseDTO.getDescription());
        
        Course updated = courseRepository.save(existing);
        return ResponseEntity.ok(convertToDTO(updated));
    }
    
    /**
     * Delete a course
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        if (!courseRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        courseRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Convert Course entity to DTO
     */
    private CourseDTO convertToDTO(Course course) {
        return new CourseDTO(
            course.getId(),
            course.getCourseCode(),
            course.getCourseName(),
            course.getDescription()
        );
    }
    
    /**
     * Convert CourseDTO to Course entity
     */
    private Course convertToEntity(CourseDTO dto) {
        Course course = new Course();
        course.setCourseCode(dto.getCourseCode());
        course.setCourseName(dto.getCourseName());
        course.setDescription(dto.getDescription());
        return course;
    }
}
