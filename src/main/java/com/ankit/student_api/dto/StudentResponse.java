package com.ankit.student_api.dto;

import java.util.List;

public class StudentResponse {
    private Long id;
    private String name;
    private String course;
    private int age;
    private Long departmentId;
    private String departmentName;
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

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}
