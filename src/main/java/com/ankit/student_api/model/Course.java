package com.ankit.student_api.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity 
public class Course {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long courseId;
    private String courseName;
    @ManyToMany(mappedBy="courses")
    private List<Student> students= new ArrayList<>();

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long couseId) {
        this.courseId = couseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }


    
}
