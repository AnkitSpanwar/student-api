package com.ankit.student_api.exception;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;
@Constraint(validatedBy = DateRangeValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDateRange{
    String message() default "Invalid date range:End date cannot be before start date";
    Class<?> []groups() default{};
    Class<? extends Payload>[] payload() default {};
    
}

