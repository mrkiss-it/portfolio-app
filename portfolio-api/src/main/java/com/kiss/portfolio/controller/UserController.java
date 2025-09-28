package com.kiss.portfolio.controller;

import com.kiss.portfolio.entity.User;
import com.kiss.portfolio.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    @Autowired
    private UserService userService;
    
    @GetMapping("/{userId}")
    public User getUser (@PathVariable String userId) {
        return userService.findUserById(userId);
    }
}
