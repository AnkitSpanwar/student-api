package com.ankit.student_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import com.ankit.student_api.service.CourseService;
import com.ankit.student_api.dto.CourseResponse;
import org.springframework.http.ResponseEntity;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestBody;
import com.ankit.student_api.dto.CourseRequest;

import jakarta.validation.Valid;



@RestController 
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;
    
    public CourseController(CourseService courseService)
    {
        this.courseService=courseService;
    }

    @GetMapping
    public ResponseEntity<List<CourseResponse>>getCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }
    @PostMapping
    public ResponseEntity<CourseResponse> createCourse(@Valid @RequestBody CourseRequest courseRequest) {

        
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.createCourse(courseRequest));
    }
    
    
    
}
