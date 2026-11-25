package com.ankit.student_api.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class StudentRequest {
    @NotBlank 
    private String name;
    @Positive 
    private int age;
    @NotBlank 
    private String course;
    @NotNull(message="Department ID is required!")
    private Long departmentId;
    private List<Long> courseIds = new ArrayList<>();

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    
    public String getCourse() {
        return course;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public List<Long> getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(List<Long> courseIds) {
        this.courseIds = courseIds;
    }

    
}

