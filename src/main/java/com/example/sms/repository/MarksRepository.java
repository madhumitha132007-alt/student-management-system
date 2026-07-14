package com.example.sms.repository;

import com.example.sms.model.Marks;
import com.example.sms.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MarksRepository extends JpaRepository<Marks, Long> {
    List<Marks> findByStudent(Student student);
}
