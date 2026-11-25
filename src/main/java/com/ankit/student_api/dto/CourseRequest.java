package com.ankit.student_api.dto;

import jakarta.validation.constraints.NotBlank;

public class CourseRequest {

    @NotBlank 
    private String courseName;

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    
}
