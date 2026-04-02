package com.example.demo.service;

import com.example.demo.entity.StudentEntity;
import com.example.demo.entity.StudentResultEntity;
import com.example.demo.entity.SubjectEntity;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.StudentResultRepository;
import com.example.demo.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentResultService {

    private final StudentResultRepository studentResultRepository;

    private final StudentRepository studentRepository;

    private final SubjectRepository subjectRepository;

    private StudentResultService(StudentResultRepository studentResultRepository, StudentRepository studentRepository, SubjectRepository subjectRepository) {
        this.studentResultRepository = studentResultRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }

    public StudentResultEntity addpoint(String studentId,String subjectId,Double point){
        StudentEntity student = studentRepository.findById(studentId).orElse(null);
        SubjectEntity subject = subjectRepository.findById(subjectId).orElse(null);
        StudentResultEntity studentResultEntity = new StudentResultEntity();
        studentResultEntity.setStudent(student);
        studentResultEntity.setSubject(subject);
        studentResultEntity.setPoint(point);
        return studentResultRepository.save(studentResultEntity);
    }
}
