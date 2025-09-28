package com.kiss.portfolio.repository;

import com.kiss.portfolio.entity.UserRole;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface UserRoleRepository extends MongoRepository<UserRole, String> {
    List<UserRole> findByUserId(String userId);
}