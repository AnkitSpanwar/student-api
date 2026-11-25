package com.ankit.student_api.dto;

import com.ankit.student_api.model.Department;
import com.ankit.student_api.dto.CourseResponse;
import java.util.List;

public class StudentResponse {
    private Long id;
    private String name;
    private String course;
    private int age;
    private Department department;
    private List<CourseResponse> courses;
    
    public List<CourseResponse> getCourses() {
        return courses;
    }
    public void setCourses(List<CourseResponse> courses) {
        this.courses = courses;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
