package com.ankit.student_api.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;

import com.ankit.student_api.model.Course;

public interface CourseRepository extends JpaRepository<Course,Long>{
    
}
