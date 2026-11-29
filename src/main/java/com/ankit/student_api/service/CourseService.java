package com.ankit.student_api.service;

import org.springframework.stereotype.Service;

import com.ankit.student_api.model.Course;
import com.ankit.student_api.repository.CourseRepository;
import com.ankit.student_api.dto.CourseRequest;
import com.ankit.student_api.dto.CourseResponse;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

import java.util.*;

import com.ankit.student_api.dto.StudentResponse;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository)
    {
        this.courseRepository=courseRepository;
    }

    public CourseResponse createCourse(CourseRequest courseRequest)
    {
        Course newCourse = new Course();
        newCourse.setCourseName(courseRequest.getCourseName());
        Course savedCourse=courseRepository.save(newCourse);
        return convertToCourseResponse(savedCourse); 
    }
    public List<CourseResponse> getAllCourses()
    {
        return courseRepository.findAll()
            .stream()
            .map(this::convertToCourseResponse)
            .toList();
    }

    public CourseResponse convertToCourseResponse(Course course)
    {
        CourseResponse courseResponse= new CourseResponse();
        courseResponse.setCourseId(course.getCourseId());
        courseResponse.setCourseName(course.getCourseName());
        return courseResponse;
    }   
    
}
