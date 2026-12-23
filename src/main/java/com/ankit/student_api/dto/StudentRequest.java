package com.ankit.student_api.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import io.swagger.v3.oas.annotations.media.Schema;

public class StudentRequest {

    @Schema(
        description="Name of student",
        example="xyz"
    )
    @NotBlank 
    private String name;

    @Schema(
        description="Age of student(greater than 18)",
        example="18"
    )
    @Positive 
    private int age;

    @Schema(
        description="Course name",
        example="BCA"
    )
    @NotBlank 
    private String course;

    @Schema(
        description="Department ID",
        example="1"
    )
    @NotNull(message="Department ID is required!")
    private Long departmentId;

    @Schema(
        description="Course IDs",
        example="[1,2]"
    )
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

