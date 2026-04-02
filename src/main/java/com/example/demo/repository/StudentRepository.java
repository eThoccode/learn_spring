package com.example.demo.repository;

import com.example.demo.entity.StudentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository<StudentEntity, String> {
    Page<StudentEntity> findAll(Pageable pageable);

    Page<StudentEntity> findByNameContaining(String name,Pageable pageable);

}
