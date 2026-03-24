package com.blog.manager.Controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.manager.Dto.LoginDto;
import com.blog.manager.Models.User;
import com.blog.manager.Repository.UserRepository;

@RestController
@RequestMapping("/api/users")
public class UserController {
 @Autowired
 private UserRepository userRepository; 
 @PostMapping("/register")
 public User createUser(@RequestBody User user) {
        user.setStatus(true);
        return userRepository.save(user);
    }
 @PostMapping("/login")
 public ResponseEntity<?> login(@RequestBody LoginDto loginRequest) {
    return userRepository.findByEmail(loginRequest.getEmail())
        .filter(user -> user.getPassword().equals(loginRequest.getPassword()))
        .map(user -> ResponseEntity.ok(user)) 
        .orElse(ResponseEntity.status(401).build());
}
}
