package com.ankit.student_api.exception;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResponseStatusException.class)
    public ProblemDetail handleResponseStatusException(ResponseStatusException ex)
    {
        log.warn("Request failed with status: {}, reason: {}",
         ex.getStatusCode(), ex.getReason());
        return ProblemDetail.forStatusAndDetail(
            ex.getStatusCode(), ex.getReason()
        );
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException(MethodArgumentNotValidException ex)
    {
        List<FieldError>errors = ex.getBindingResult().getFieldErrors();

        Map<String,List<String>> fieldErrors=new java.util.HashMap<>();

        for (var error : errors){
            fieldErrors.computeIfAbsent(error.getField(),key->new java.util.ArrayList<>())
            .add(error.getDefaultMessage());
        }

        Map<String,String>globalErrors=new java.util.HashMap<>();

        for(var error:ex.getBindingResult().getGlobalErrors()){
            globalErrors.put(error.getObjectName(),error.getDefaultMessage());
        }
        ProblemDetail problemDetail=ProblemDetail.forStatus(400);
        problemDetail.setTitle("Validation Failed");
        problemDetail.setDetail("One or more fields are invalid.");
        problemDetail.setProperty("Errors:",fieldErrors);
        problemDetail.setProperty("globalErrors", globalErrors);
        return problemDetail;
        
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleHttpMessageNotReadableException(HttpMessageNotReadableException ex)
    {
        ProblemDetail problemDetail=ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problemDetail.setTitle("Invalid Request Body");
        problemDetail.setDetail("Request body contains invalid or malformed data");
        problemDetail.setProperty("Error:",ex.getMessage());
        return problemDetail;
    }

    private static final Logger log=
        LoggerFactory.getLogger(GlobalExceptionHandler.class);
}