package com.sgm.controller;

import com.sgm.dto.AvailabilityDTO;
import com.sgm.entity.Availability;
import com.sgm.entity.Student;
import com.sgm.repository.AvailabilityRepository;
import com.sgm.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/availability")
@CrossOrigin(origins = "*")
public class AvailabilityController {
    
    @Autowired
    private AvailabilityRepository availabilityRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    /**
     * Get all availability records
     */
    @GetMapping
    public ResponseEntity<List<AvailabilityDTO>> getAllAvailability() {
        List<Availability> records = availabilityRepository.findAll();
        List<AvailabilityDTO> dtos = records.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    /**
     * Get availability records for a specific student
     */
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<AvailabilityDTO>> getAvailabilityByStudent(
            @PathVariable Long studentId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        List<Availability> records = availabilityRepository.findByStudent(studentOpt.get());
        List<AvailabilityDTO> dtos = records.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    /**
     * Create a new availability record
     */
    @PostMapping
    public ResponseEntity<AvailabilityDTO> createAvailability(
            @RequestParam Long studentId,
            @RequestBody AvailabilityDTO availabilityDTO) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Availability availability = convertToEntity(availabilityDTO);
        availability.setStudent(studentOpt.get());
        Availability saved = availabilityRepository.save(availability);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(saved));
    }
    
    /**
     * Update an availability record
     */
    @PutMapping("/{id}")
    public ResponseEntity<AvailabilityDTO> updateAvailability(
            @PathVariable Long id,
            @RequestBody AvailabilityDTO availabilityDTO) {
        Optional<Availability> existingOpt = availabilityRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Availability existing = existingOpt.get();
        existing.setDayOfWeek(availabilityDTO.getDayOfWeek());
        existing.setTimeSlot(availabilityDTO.getTimeSlot());
        existing.setIsAvailable(availabilityDTO.getIsAvailable());
        
        Availability updated = availabilityRepository.save(existing);
        return ResponseEntity.ok(convertToDTO(updated));
    }
    
    /**
     * Delete an availability record
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAvailability(@PathVariable Long id) {
        if (!availabilityRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        availabilityRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Convert Availability entity to DTO
     */
    private AvailabilityDTO convertToDTO(Availability availability) {
        return new AvailabilityDTO(
            availability.getId(),
            availability.getDayOfWeek(),
            availability.getTimeSlot(),
            availability.getIsAvailable()
        );
    }
    
    /**
     * Convert AvailabilityDTO to Availability entity
     */
    private Availability convertToEntity(AvailabilityDTO dto) {
        Availability availability = new Availability();
        availability.setDayOfWeek(dto.getDayOfWeek());
        availability.setTimeSlot(dto.getTimeSlot());
        availability.setIsAvailable(dto.getIsAvailable());
        return availability;
    }
}
