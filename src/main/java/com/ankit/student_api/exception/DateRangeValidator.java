package com.ankit.student_api.exception;

import com.ankit.student_api.dto.BookingRequest;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange,BookingRequest> {
    
    @Override 
    public boolean isValid(BookingRequest bookingRequest, ConstraintValidatorContext context){
         
        if(bookingRequest.getStartDate()==null || bookingRequest.getEndDate()==null){
            return true;
        }
        return !bookingRequest.getEndDate().isBefore(bookingRequest.getStartDate());
    }
}
