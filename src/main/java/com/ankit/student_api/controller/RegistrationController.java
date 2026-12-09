package com.ankit.student_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ankit.student_api.dto.RegisterationRequest;

import jakarta.validation.Valid;


@RestController 
@RequestMapping("/registration")
public class RegistrationController {
    @PostMapping
    public ResponseEntity<RegisterationRequest> createRegistration(@Valid @RequestBody RegisterationRequest request) {
        
        return ResponseEntity.ok(request);
        
    }
    
}