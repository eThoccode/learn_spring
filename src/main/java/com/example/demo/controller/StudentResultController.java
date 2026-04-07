package com.example.demo.controller;


import com.example.demo.entity.StudentResultEntity;
import com.example.demo.entity.dto.request.StudentResultRequest;
import com.example.demo.service.StudentResultService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    public Page<StudentResultEntity> getPointGreaterThan(@RequestParam Double point,@RequestParam(defaultValue = "0") int page,@RequestParam int size) {
        return studentResultService.getByPointGreaterThan(point,page,size);
    }

    public List<StudentResultEntity> topStudent(){
        return studentResultService.getTopStudent();
    }

    public List<StudentResultEntity> getStudentAndSubject(String name,String subject_name){
        return studentResultService.getStudentAndSubjectByName(name,subject_name);
    }
}
