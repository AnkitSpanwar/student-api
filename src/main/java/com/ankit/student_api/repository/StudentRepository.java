package com.ankit.student_api.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import com.ankit.student_api.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

    List<Student> findByName(String name);
    List<Student> findByAgeGreaterThan(int age);
    List<Student> findByCourse(String course);
    @Query("SELECT s FROM Student s WHERE s.age>:age")
    List<Student> findAdultStudents(@Param("age") int age);
    @Query(value="SELECT * FROM student WHERE age>:age",nativeQuery = true)
    List<Student> findStudentByNativeAge(@Param("age")int age);
    @Query("SELECT s FROM Student s JOIN FETCH s.department JOIN FETCH s.courses")
    List<Student> findAllWithDepartment();


}