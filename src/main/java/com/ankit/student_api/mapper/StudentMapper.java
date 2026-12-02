package com.ankit.student_api.mapper;

import java.util.ArrayList;
import java.util.List;

import com.ankit.student_api.dto.CourseResponse;
import com.ankit.student_api.dto.StudentResponse;
import com.ankit.student_api.model.Course;
import com.ankit.student_api.model.Department;
import com.ankit.student_api.model.Student;

public class StudentMapper {
    
    public static StudentResponse toResponse(Student student) {
        Department department = student.getDepartment();
        StudentResponse.StudentResponseBuilder builder = StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .course(student.getCourse())
                .age(student.getAge())
                .departmentId(department != null ? department.getId() : null)
                .departmentName(department != null ? department.getName() : null);

                List<CourseResponse> courseResponses = new ArrayList<>();

                for (Course course : student.getCourses()) {
                    courseResponses.add(CourseMapper.toResponse(course));
                }

                builder.courses(courseResponses);

        return builder.build();
    }

}
