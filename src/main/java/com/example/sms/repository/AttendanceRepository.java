package com.example.sms.repository;

import com.example.sms.model.Attendance;
import com.example.sms.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudentOrderByDateDesc(Student student);
}
