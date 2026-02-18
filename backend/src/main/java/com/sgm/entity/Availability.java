package com.sgm.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "availability", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"student_id", "day_of_week", "time_slot"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Availability {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    @Column(nullable = false)
    private String dayOfWeek; // MONDAY, TUESDAY, ..., SUNDAY
    
    @Column(nullable = false)
    private Integer timeSlot; // 0-23 representing hours (0 = 12:00 AM, 23 = 11:00 PM)
    
    @Column(nullable = false)
    private Boolean isAvailable; // true if student is available
}
