package com.ankit.student_api.service;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ankit.student_api.repository.CourseRepository;
import com.ankit.student_api.repository.DepartmentRepository;
import com.ankit.student_api.repository.StudentRepository;
import com.ankit.student_api.dto.StudentRequest;
import com.ankit.student_api.dto.StudentResponse;
import com.ankit.student_api.model.Department;
import com.ankit.student_api.model.Student;
import com.ankit.student_api.model.Course;
import com.ankit.student_api.mapper.CourseMapper;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;

import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;


@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;
    @Mock
    private DepartmentRepository departmentRepository;
    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void testGetStudentById(){
        Student student= new Student();
        student.setAge(18);
        student.setName("Rahul");
        student.setId(1L);
        when(studentRepository.findById(1L))
        .thenReturn(Optional.of(student));

        StudentResponse response=studentService.getStudentById(1L);

        assertEquals(1L,response.getId());
        assertEquals("Rahul",response.getName());
        assertEquals(18,response.getAge());

        verify(studentRepository).findById(1L);
        


    }

    @Test
    void testGetStudentByIdNotFound()
    {
        when(studentRepository.findById(1L))
        .thenReturn(Optional.empty());


        ResponseStatusException exception=
             assertThrows(ResponseStatusException.class,()->studentService.getStudentById(1L));

        
        assertEquals(HttpStatus.NOT_FOUND,exception.getStatusCode());
        assertEquals("Student not found",exception.getReason());

        verify(studentRepository).findById(1L);
    }

    @Test
    void testDeleteStudent(){

        Student student= new Student();
        student.setAge(18);
        student.setName("Rahul");
        student.setId(1L);
        when(studentRepository.findById(1L))
        .thenReturn(Optional.of(student));

        studentService.deleteStudent(student.getId());

        verify(studentRepository).findById(1L);
        verify(studentRepository).delete(student);
    }

    @Test
    void testDeleteStudentNotFound(){

        Student student= new Student();
        student.setAge(18);
        student.setName("Rahul");
        student.setId(1L);
        when(studentRepository.findById(1L))
        .thenReturn(Optional.empty());
        
        ResponseStatusException exception=
             assertThrows(ResponseStatusException.class,()->studentService.deleteStudent(1L));

        
        assertEquals(HttpStatus.NOT_FOUND,exception.getStatusCode());
        assertEquals("Student not found",exception.getReason());

        verify(studentRepository).findById(1L);
        verify(studentRepository,never()).delete(any(Student.class));
    }

    @Test
    void testCreateStudent(){
        
        StudentRequest studentRequest=new StudentRequest();
        studentRequest.setAge(18);
        studentRequest.setName("Rahul");
        studentRequest.setDepartmentId(1L);
        studentRequest.setCourse("Computer Science");
        studentRequest.setCourseIds(List.of(1L, 2L));

        Department department= new Department();
        department.setId(1L);
        department.setName("Engineering");

        when(departmentRepository.findById(1L))
        .thenReturn(Optional.of(department));

        Course course=new Course();
        Course course2=new Course();
        course.setCourseId(1L);
        course.setCourseName("Java");
        course2.setCourseId(2L);
        course2.setCourseName("Springboot");

        when(courseRepository.findById(1L))
        .thenReturn(Optional.of(course));
         when(courseRepository.findById(2L))
        .thenReturn(Optional.of(course2));

        Student savedStudent= new Student();
        savedStudent.setAge(18);
        savedStudent.setId(1L);
        savedStudent.setName("Rahul");
        savedStudent.setCourse("Computer Science");
        savedStudent.setCourses(List.of(course,course2));
        savedStudent.setDepartment(department); 

        when(studentRepository.save(any(Student.class)))
        .thenReturn(savedStudent);

        StudentResponse response = studentService.createStudent(studentRequest);

        assertEquals(1L,response.getId());
        assertEquals("Rahul",response.getName());
        assertEquals(18,response.getAge());
        assertEquals("Computer Science",response.getCourse());
        assertEquals(course.getCourseId(),response.getCourses().get(0).getCourseId());
        assertEquals(course2.getCourseId(),response.getCourses().get(1).getCourseId());
        assertEquals(course.getCourseName(),response.getCourses().get(0).getCourseName());
        assertEquals(course2.getCourseName(),response.getCourses().get(1).getCourseName());
        assertEquals(department.getName(),response.getDepartmentName());
        assertEquals(department.getId(),response.getDepartmentId());
        assertEquals(2, response.getCourses().size());

        verify(departmentRepository).findById(1L);
        verify(courseRepository).findById(1L);
        verify(courseRepository).findById(2L);
        verify(studentRepository).save(any(Student.class));
            


    }




    
}
