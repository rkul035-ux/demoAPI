package com.example.demoapi.controllers;

import com.example.demoapi.config.JwtUtil;
import com.example.demoapi.model.User;
import com.example.demoapi.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth/user")
public class UserController {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    Logger logger = LoggerFactory.getLogger(UserController.class);

    public UserController(UserRepository userRepository, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }


    @GetMapping("/{id}")
    public User testHome(@PathVariable Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello, you are authenticated";
    }


}
