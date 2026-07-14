package com.example.sms.controller;

import com.example.sms.model.Marks;
import com.example.sms.model.Student;
import com.example.sms.service.MarksService;
import com.example.sms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/marks")
public class MarksController {

    @Autowired
    private MarksService marksService;

    @Autowired
    private StudentService studentService;

    @GetMapping("/{studentId}")
    public String viewMarks(@PathVariable Long studentId, Model model) {
        Student student = studentService.getStudentById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        model.addAttribute("student", student);
        model.addAttribute("marksRecords", marksService.getMarksForStudent(student));
        return "marks";
    }

    @PostMapping("/{studentId}/add")
    public String addMarks(@PathVariable Long studentId,
                            @RequestParam String subject,
                            @RequestParam double marksObtained,
                            @RequestParam double maxMarks) {

        Student student = studentService.getStudentById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Marks marks = new Marks();
        marks.setStudent(student);
        marks.setSubject(subject);
        marks.setMarksObtained(marksObtained);
        marks.setMaxMarks(maxMarks);
        marksService.saveMarks(marks);

        return "redirect:/marks/" + studentId;
    }
}
