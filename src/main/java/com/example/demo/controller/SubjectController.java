package com.example.demo.controller;

import com.example.demo.entity.StudentResultEntity;
import com.example.demo.entity.SubjectEntity;
import com.example.demo.entity.dto.response.SubjectPoinResponse;
import com.example.demo.entity.dto.response.SubjectResponse;
import com.example.demo.service.SubjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/subject")
public class SubjectController {

    private final SubjectService subjectService;
    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping
    public List<SubjectEntity> getAll(){
        return subjectService.getAllSubjects();
    }

    @GetMapping("/{id}")
    public Optional<SubjectEntity> getSubject(@PathVariable String id){
        return subjectService.getSubjectsById(id);
    }

    @PostMapping
    public SubjectEntity createSubject(@RequestBody SubjectEntity subject){
        return subjectService.createSubject(subject);
    }

    @PutMapping("/{id}")
    public SubjectEntity updateSubject(@PathVariable String id, @RequestBody SubjectEntity subject){
        return subjectService.updateSubject(id, subject);
    }

    @DeleteMapping("/{id}")
    public void deleteSubject(@PathVariable String id){
        subjectService.deleteSubject(id);
    }

    @GetMapping("/detail_subject/{id}")
    public SubjectResponse getSubjectDetail(@PathVariable String id){

        List<StudentResultEntity> result = subjectService.findStudentResultEntityById(id);

        List<SubjectPoinResponse> student = result.stream().map(r-> new SubjectPoinResponse(r.getStudent().getName(), r.getPoint())).toList();

        String subjectName = result.getFirst().getSubject().getName();

        return new SubjectResponse(subjectName, student);
    }
}
