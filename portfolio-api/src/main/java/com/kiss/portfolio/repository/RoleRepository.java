package com.kiss.portfolio.repository;

import com.kiss.portfolio.entity.Role;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RoleRepository extends MongoRepository<Role, String> {}
