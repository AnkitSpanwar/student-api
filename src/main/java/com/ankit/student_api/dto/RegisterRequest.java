package com.ankit.student_api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter 
@Setter
@NoArgsConstructor 
public class RegisterRequest{
    
    @NotBlank(message="Username is required!")
    @Size(min=3, max=20, message="Username must be between 3 and 20 characters!")
    private String username;
    @NotBlank(message="Password is required!")
    @Size(min=6, max=100, message="Password must be between 6 and 100 characters!")
    private String password;


}