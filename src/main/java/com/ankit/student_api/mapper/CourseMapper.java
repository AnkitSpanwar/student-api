package com.ankit.student_api.mapper;

import com.ankit.student_api.dto.CourseResponse;
import com.ankit.student_api.model.Course;

public class CourseMapper {

    public static CourseResponse toResponse(Course course){

        return CourseResponse.builder()
                .courseId(course.getCourseId())
                .courseName(course.getCourseName())
                .build();

    }
    
}
