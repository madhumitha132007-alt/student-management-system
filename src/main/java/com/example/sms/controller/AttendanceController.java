package com.example.sms.controller;

import com.example.sms.model.Attendance;
import com.example.sms.model.Student;
import com.example.sms.service.AttendanceService;
import com.example.sms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private StudentService studentService;

    @GetMapping("/{studentId}")
    public String viewAttendance(@PathVariable Long studentId, Model model) {
        Student student = studentService.getStudentById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        model.addAttribute("student", student);
        model.addAttribute("attendanceRecords", attendanceService.getAttendanceForStudent(student));
        model.addAttribute("today", LocalDate.now());
        return "attendance";
    }

    @PostMapping("/{studentId}/mark")
    public String markAttendance(@PathVariable Long studentId,
                                  @RequestParam String date,
                                  @RequestParam String status) {

        Student student = studentService.getStudentById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setDate(LocalDate.parse(date));
        attendance.setStatus(status);
        attendanceService.saveAttendance(attendance);

        return "redirect:/attendance/" + studentId;
    }
}
