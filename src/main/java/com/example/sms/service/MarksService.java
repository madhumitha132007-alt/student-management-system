package com.example.sms.service;

import com.example.sms.model.Marks;
import com.example.sms.model.Student;
import com.example.sms.repository.MarksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarksService {

    @Autowired
    private MarksRepository marksRepository;

    public List<Marks> getMarksForStudent(Student student) {
        return marksRepository.findByStudent(student);
    }

    public Marks saveMarks(Marks marks) {
        return marksRepository.save(marks);
    }
}
