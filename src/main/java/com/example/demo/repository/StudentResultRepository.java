package com.example.demo.repository;

import com.example.demo.entity.StudentEntity;
import com.example.demo.entity.StudentResultEntity;
import com.example.demo.entity.SubjectEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface StudentResultRepository extends MongoRepository<StudentResultEntity, String> {

    List<StudentResultEntity> findStudentResultEntityByStudent(String id);

    List<StudentResultEntity> findStudentResultEntityBySubject(String id);
}
