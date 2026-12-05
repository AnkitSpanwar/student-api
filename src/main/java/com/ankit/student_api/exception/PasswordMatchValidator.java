package com.ankit.student_api.exception;


import com.ankit.student_api.dto.RegisterRequest;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch,RegisterRequest> {
    @Override 
    public boolean isValid(RegisterRequest registerationRequest, ConstraintValidatorContext context){
        if(registerationRequest.getPassword()==null || registerationRequest.getConfirmPassword()==null){
            return true;
        }
        return registerationRequest.getPassword().equals(registerationRequest.getConfirmPassword());
    }
    

}
