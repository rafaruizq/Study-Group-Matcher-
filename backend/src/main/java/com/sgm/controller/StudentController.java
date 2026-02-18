package com.sgm.controller;

import com.sgm.dto.StudentDTO;
import com.sgm.entity.Course;
import com.sgm.entity.Student;
import com.sgm.repository.CourseRepository;
import com.sgm.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    /**
     * Get all students
     */
    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentDTO> dtos = students.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    /**
     * Get a student by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentRepository.findById(id);
        if (student.isPresent()) {
            return ResponseEntity.ok(convertToDTO(student.get()));
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Create a new student
     */
    @PostMapping
    public ResponseEntity<StudentDTO> createStudent(@RequestBody StudentDTO studentDTO) {
        Student student = convertToEntity(studentDTO);
        Student savedStudent = studentRepository.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(savedStudent));
    }
    
    /**
     * Update an existing student
     */
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentDTO studentDTO) {
        Optional<Student> existingOpt = studentRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Student existing = existingOpt.get();
        existing.setFirstName(studentDTO.getFirstName());
        existing.setLastName(studentDTO.getLastName());
        existing.setEmail(studentDTO.getEmail());
        existing.setMajor(studentDTO.getMajor());
        existing.setPhoneNumber(studentDTO.getPhoneNumber());
        
        Student updated = studentRepository.save(existing);
        return ResponseEntity.ok(convertToDTO(updated));
    }
    
    /**
     * Delete a student
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Add a course to a student
     */
    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<StudentDTO> addCourseToStudent(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        
        if (studentOpt.isEmpty() || courseOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Student student = studentOpt.get();
        Course course = courseOpt.get();
        
        student.getCourses().add(course);
        Student updated = studentRepository.save(student);
        
        return ResponseEntity.ok(convertToDTO(updated));
    }
    
    /**
     * Remove a course from a student
     */
    @DeleteMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<StudentDTO> removeCourseFromStudent(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        
        if (studentOpt.isEmpty() || courseOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Student student = studentOpt.get();
        Course course = courseOpt.get();
        
        student.getCourses().remove(course);
        Student updated = studentRepository.save(student);
        
        return ResponseEntity.ok(convertToDTO(updated));
    }
    
    /**
     * Convert Student entity to DTO
     */
    private StudentDTO convertToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getEmail());
        dto.setMajor(student.getMajor());
        dto.setPhoneNumber(student.getPhoneNumber());
        // Note: courses and availability sets will need additional mapping if needed
        return dto;
    }
    
    /**
     * Convert StudentDTO to Student entity
     */
    private Student convertToEntity(StudentDTO dto) {
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setMajor(dto.getMajor());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setCourses(new HashSet<>());
        student.setAvailability(new HashSet<>());
        return student;
    }
}
