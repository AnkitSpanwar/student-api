package com.ankit.student_api.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.Builder;

@Builder 
@ToString 
@NoArgsConstructor 
@Getter
@Setter
@AllArgsConstructor 
public class StudentResponse {
    private Long id;
    private String name;
    private String course;

    @Builder.Default
    private int age=18;
    private Long departmentId;
    private String departmentName;
    private List<CourseResponse> courses;
}
