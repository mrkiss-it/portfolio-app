package com.kiss.portfolio.repository;

import com.kiss.portfolio.entity.Project;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProjectRepository extends MongoRepository<Project, String> {}
