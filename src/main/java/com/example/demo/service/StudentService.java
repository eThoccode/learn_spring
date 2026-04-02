package com.example.demo.service;

import com.example.demo.entity.StudentEntity;
import com.example.demo.entity.StudentResultEntity;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.StudentResultRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    private final StudentResultRepository studentResultRepository;

    public StudentService(StudentRepository studentRepository, StudentResultRepository studentResultRepository) {
        this.studentRepository = studentRepository;
        this.studentResultRepository = studentResultRepository;
    }



    public Page<StudentEntity> getAllStudents(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return studentRepository.findAll(pageable);
    }

    public Optional<StudentEntity> getById(String id){
        return studentRepository.findById(id);
    }

    public StudentEntity create(StudentEntity studentEntity){
        return studentRepository.save(studentEntity);
    }
    public StudentEntity update(String id,StudentEntity studentEntity){
        studentEntity.setId(id);
        return studentRepository.save(studentEntity);
    }

    public void deleteById(String id){
        studentRepository.deleteById(id);
    }

    public List<StudentResultEntity> getStudentDetail(String id){

        return studentResultRepository.findStudentResultEntityByStudent(id);
    }

    public Page<StudentEntity> getStudentByName(String name,int page,int size){
        Pageable pageable = PageRequest.of(page, size);
        return studentRepository.findByNameContaining(name,pageable);
    }
}
