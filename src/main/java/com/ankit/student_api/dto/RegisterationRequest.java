package com.ankit.student_api.dto;

import com.ankit.student_api.exception.PasswordMatch;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@PasswordMatch 
public class RegisterationRequest {
    
    @NotBlank(message="Name cannot be blank")
    private String name;
    
    @NotBlank(message="Email cannot be blank")
    @Email(message="Invalid email format")
    private String email;

    @NotNull(message="Cannot be null")
    @Min(value=18,message="Age must be at least 18")
    @Max(value=100,message="Age must be less than or equal to 100")
    private int age;
    
    
    @NotNull(message="Password cannot be null")
    @Size(min=8,message="Password must be at least 8 characters long")
    private String password;

    @NotNull(message="Please confirm your password")
    @Size(min=8,message="Passwords must match") 
    private String confirmPassword;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }



}
