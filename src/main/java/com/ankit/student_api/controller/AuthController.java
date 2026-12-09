package com.ankit.student_api.controller;

import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import com.ankit.student_api.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ankit.student_api.dto.RegisterRequest;
import org.springframework.http.HttpStatus;

import com.ankit.student_api.dto.LoginRequest;
import com.ankit.student_api.dto.LoginResponse;


@RequestMapping("/auth")
@RequiredArgsConstructor 
@RestController
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest registerRequest) {
        authService.registerUser(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
        
          
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest)
    {

        String token = authService.loginUser(loginRequest);

        return ResponseEntity.ok(new LoginResponse(token));

    }
    


    
}
