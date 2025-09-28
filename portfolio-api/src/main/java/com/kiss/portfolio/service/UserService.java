package com.kiss.portfolio.service;

import com.kiss.portfolio.entity.User;
import com.kiss.portfolio.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepo;
    
    public User findUserById (String userId) {
        return userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found!"));
    }
}
