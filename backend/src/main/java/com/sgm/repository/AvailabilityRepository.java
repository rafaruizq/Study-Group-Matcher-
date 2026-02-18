package com.sgm.repository;

import com.sgm.entity.Availability;
import com.sgm.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvailabilityRepository extends JpaRepository<Availability, Long> {
    List<Availability> findByStudent(Student student);
    List<Availability> findByStudentAndDayOfWeek(Student student, String dayOfWeek);
}
