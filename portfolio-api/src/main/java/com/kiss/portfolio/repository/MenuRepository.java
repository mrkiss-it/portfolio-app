package com.kiss.portfolio.repository;

import com.kiss.portfolio.entity.Menu;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MenuRepository extends MongoRepository<Menu, String> {}
