package com.example.sms.service;

import com.example.sms.model.Attendance;
import com.example.sms.model.Student;
import com.example.sms.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    public List<Attendance> getAttendanceForStudent(Student student) {
        return attendanceRepository.findByStudentOrderByDateDesc(student);
    }

    public Attendance saveAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }
}
