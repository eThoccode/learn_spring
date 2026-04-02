package com.example.demo.controller;


import com.example.demo.entity.StudentEntity;
import com.example.demo.entity.StudentResultEntity;
import com.example.demo.entity.dto.response.StudentPointResponse;
import com.example.demo.entity.dto.response.StudentResponse;
import com.example.demo.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public Page<StudentEntity> getAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return studentService.getAllStudents(page, size);
    }

    @GetMapping("/{id}")
    public Optional<StudentEntity> getOne(@PathVariable String id){
        return studentService.getById(id);
    }

    @PostMapping
    public StudentEntity createStudent(@RequestBody StudentEntity studentEntity){
        return studentService.create(studentEntity);
    }

    @PutMapping("/{id}")
    public StudentEntity updateStudent(@PathVariable String id, @RequestBody StudentEntity studentEntity){
        return studentService.update(id, studentEntity);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable String id){
        studentService.deleteById(id);
    }

    @GetMapping("/detail_student/{id}")
    public StudentResponse getStudentDetail(@PathVariable String id){

        List<StudentResultEntity> studentResult = studentService.getStudentDetail(id);

        List<StudentPointResponse> subject = studentResult.stream().map(r-> new StudentPointResponse(r.getSubject().getName(), r.getPoint())).toList();

        String studentName = studentResult.getFirst().getStudent().getName();
        return new StudentResponse(studentName, subject);
    }

    @GetMapping("/search")
    public Page<StudentEntity> getStudentByName(@RequestParam String name, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return studentService.getStudentByName(name, page, size);
    }

}
