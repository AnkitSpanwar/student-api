package com.ankit.student_api.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ankit.student_api.dto.StudentRequest;
import com.ankit.student_api.dto.StudentResponse;
import com.ankit.student_api.dto.CourseResponse;
import com.ankit.student_api.model.Course;
import com.ankit.student_api.model.Department;
import com.ankit.student_api.model.Student;
import com.ankit.student_api.repository.DepartmentRepository;
import com.ankit.student_api.repository.StudentRepository;
import com.ankit.student_api.repository.CourseRepository;
@Service
public class StudentService{
    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository,DepartmentRepository departmentRepository,CourseRepository courseRepository) {
        this.studentRepository=studentRepository;
        this.departmentRepository=departmentRepository;
        this.courseRepository=courseRepository;
    }
    public StudentResponse createStudent(StudentRequest studentRequest){
        Student student=new Student();
        student.setName(studentRequest.getName());
        student.setAge(studentRequest.getAge());
        student.setCourse(studentRequest.getCourse());
        Department department=departmentRepository.findById(studentRequest.getDepartmentId())
        .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Department not found"));
        student.setDepartment(department); 

        List<Course> courses = new ArrayList<>();
        for (Long courseId : studentRequest.getCourseIds()) {
            Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Course not found: " + courseId
                ));
            courses.add(course);
        }
        student.setCourses(courses);
        
        Student savedStudent=studentRepository.save(student);
        return convertToStudentResponse(savedStudent);
    }
    public List<StudentResponse> getAllStudents(){
        return studentRepository.findAll()
        .stream()
        .map(this::convertToStudentResponse)
        .toList();
    }
    public StudentResponse updateStudent(Long Id,Student updatedStudent){
        Student existingStudent = studentRepository.findById(Id)
        .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Student not found"
        ));
        existingStudent.setName(updatedStudent.getName());
        existingStudent.setAge(updatedStudent.getAge());
        existingStudent.setCourse(updatedStudent.getCourse());
        Student savedStudent = studentRepository.save(existingStudent);
        return convertToStudentResponse(savedStudent);
    }
     public void deleteStudent(Long id){
        Student student =studentRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));
        studentRepository.delete(student);

    }
 
     public StudentResponse getStudentById(Long id) {
        Student student= studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));
                return convertToStudentResponse(student);
    }

    public StudentResponse convertToStudentResponse(Student student) {
        StudentResponse response = new StudentResponse();
        response.setId(student.getId());
        response.setName(student.getName());
        response.setCourse(student.getCourse());
        response.setAge(student.getAge());
        response.setDepartment(student.getDepartment());
        List<CourseResponse> courseResponses = new ArrayList<>();
        for (Course course:student.getCourses()){
            CourseResponse courseResponse=new CourseResponse();
            courseResponse.setCourseId(course.getCourseId());
            courseResponse.setCourseName(course.getCourseName());
            courseResponses.add(courseResponse);
        }
        response.setCourses(courseResponses);


        return response;
    }
}