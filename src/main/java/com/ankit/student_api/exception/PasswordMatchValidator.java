package com.ankit.student_api.exception;


import com.ankit.student_api.dto.RegisterationRequest;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch,RegisterationRequest> {
    @Override 
    public boolean isValid(RegisterationRequest registerationRequest, ConstraintValidatorContext context){
        if(registerationRequest.getPassword()==null || registerationRequest.getConfirmPassword()==null){
            return true;
        }
        return registerationRequest.getPassword().equals(registerationRequest.getConfirmPassword());
    }
    

}
