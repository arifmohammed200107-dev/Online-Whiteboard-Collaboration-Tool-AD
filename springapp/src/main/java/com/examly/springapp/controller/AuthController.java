package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.JwtRequest;
import com.examly.springapp.model.JwtResponse;
import com.examly.springapp.security.JwtUtil;

@RestController
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/authenticate")
    public ResponseEntity<?> authenticate(@RequestBody JwtRequest request) {

        if (!"admin".equals(request.getUsername())
                || !"admin123".equals(request.getPassword())) {

            return ResponseEntity.status(401).body("Invalid Credentials");
        }

        String token = jwtUtil.generateToken(request.getUsername());

        return ResponseEntity.ok(new JwtResponse(token));
    }
}