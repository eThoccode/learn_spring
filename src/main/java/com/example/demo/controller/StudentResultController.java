package com.example.demo.controller;


import com.example.demo.entity.StudentResultEntity;
import com.example.demo.entity.dto.request.StudentResultRequest;
import com.example.demo.service.StudentResultService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/result")
public class StudentResultController {

    private final StudentResultService studentResultService;

    private StudentResultController(StudentResultService studentResultService){
        this.studentResultService = studentResultService;
    }

    @PostMapping
    public StudentResultEntity addStudentResult(@RequestBody StudentResultRequest studentResultRequest){
        return studentResultService.addpoint(studentResultRequest.studentId(),studentResultRequest.subjectId(),studentResultRequest.point());
    }
}
