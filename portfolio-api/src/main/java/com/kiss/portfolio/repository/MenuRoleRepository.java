package com.kiss.portfolio.repository;

import com.kiss.portfolio.entity.MenuRole;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MenuRoleRepository extends MongoRepository<MenuRole, String> {
    List<MenuRole> findByRoleIdIn(List<String> roleIds);
}