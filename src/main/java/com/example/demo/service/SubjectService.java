package com.example.demo.service;

import com.example.demo.entity.StudentResultEntity;
import com.example.demo.entity.SubjectEntity;
import com.example.demo.repository.StudentResultRepository;
import com.example.demo.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;

    private final StudentResultRepository studentResultRepository;

    public SubjectService(SubjectRepository subjectRepository, StudentResultRepository studentResultRepository) {
        this.subjectRepository = subjectRepository;
        this.studentResultRepository = studentResultRepository;
    }

    public List<SubjectEntity> getAllSubjects(){
        return subjectRepository.findAll();
    }

    public Optional<SubjectEntity> getSubjectsById(String id){
        return subjectRepository.findById(id);
    }

    public SubjectEntity createSubject(SubjectEntity subjectEntity){
        return subjectRepository.save(subjectEntity);
    }

    public SubjectEntity updateSubject(String id,SubjectEntity subjectEntity){
        subjectEntity.setId(id);
        return subjectRepository.save(subjectEntity);
    }

    public void deleteSubject(String id){
        subjectRepository.deleteById(id);
    }

    public List<StudentResultEntity> findStudentResultEntityById(String id){
        return studentResultRepository.findStudentResultEntityBySubject(id);
    }
}
