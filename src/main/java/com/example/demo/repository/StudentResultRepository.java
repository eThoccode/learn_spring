package com.example.demo.repository;


import com.example.demo.entity.StudentResultEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface StudentResultRepository extends MongoRepository<StudentResultEntity, String> {

    List<StudentResultEntity> findStudentResultEntityById(String id);

    Page<StudentResultEntity> findByPointGreaterThan(Double point, Pageable pageable);

    @Aggregation({
            "{$match :  {point : {$gte : 8}}}",
            "{$lookup :  {from : 'students', localField : 'student', foreignField : '_id', as : 'student'}}",
            "{$sort : {point : -1}}"
    })
    List<StudentResultEntity> findTopStudent();

    @Query("{'students.name' : ?0 , 'subject.subject_name' :  ?1 }")
    List<StudentResultEntity> findCustom(String name, String subject_name);

}
