package com.ankit.student_api.dto;

import java.time.LocalDate;

import com.ankit.student_api.exception.ValidDateRange;

import jakarta.validation.constraints.NotNull;

@ValidDateRange
public class BookingRequest {
    
    @NotNull 
    private LocalDate startDate;
    @NotNull
    private LocalDate endDate;

    public LocalDate getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    
}


