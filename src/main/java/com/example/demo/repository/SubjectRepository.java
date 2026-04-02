package com.example.demo.repository;

import com.example.demo.entity.SubjectEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SubjectRepository extends MongoRepository<SubjectEntity, String> {
}
