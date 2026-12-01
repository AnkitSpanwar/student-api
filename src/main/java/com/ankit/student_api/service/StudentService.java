package com.ankit.student_api.service;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.ankit.student_api.dto.CourseResponse;
import com.ankit.student_api.dto.StudentRequest;
import com.ankit.student_api.dto.StudentResponse;
import com.ankit.student_api.model.Course;
import com.ankit.student_api.model.Department;
import com.ankit.student_api.model.Student;
import com.ankit.student_api.repository.CourseRepository;
import com.ankit.student_api.repository.DepartmentRepository;
import com.ankit.student_api.repository.StudentRepository;
@Service
public class StudentService{
    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository,DepartmentRepository departmentRepository,CourseRepository courseRepository,CourseService courseService) {
        this.studentRepository=studentRepository;
        this.departmentRepository=departmentRepository;
        this.courseRepository=courseRepository;
    }

    @Transactional
    public StudentResponse createStudent(StudentRequest studentRequest){
        log.debug("Processing student creation");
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
         log.info("Fetching all students");
        return studentRepository.findAll()
        .stream()
        .map(this::convertToStudentResponse)
        .toList();
    }
    public List<StudentResponse> getAllStudentsWithDepartments(){
        return studentRepository.findAllWithDepartment()
        .stream()
        .map(this::convertToStudentResponse)
        .toList();
    }
    
    public Page<StudentResponse> getStudentsPaginated(int page, int size)
    {
        Pageable pageable=PageRequest.of(page,size);
        Page<Student> studentPage=studentRepository.findAll(pageable);
        return studentPage.map(this::convertToStudentResponse);
    }
    public Page<StudentResponse> getStudentsPaginatedAndSorted(int page, int size)
    {
        Pageable pageable = PageRequest.of(page,size,Sort.by("age").descending().and(Sort.by("id").ascending()));
        Page<Student> studentPage =studentRepository.findAll(pageable);
        return studentPage.map(this::convertToStudentResponse);
    }

    public List<StudentResponse> getStudentsByAgeGreaterThan(int age)
    {
        return studentRepository.findByAgeGreaterThan(age)
        .stream()
        .map(this::convertToStudentResponse)
        .toList();
    }
    public List<StudentResponse> getStudentsByNativeAge(int age)
    {
        return studentRepository.findStudentByNativeAge(age)
        .stream()
        .map(this::convertToStudentResponse)
        .toList();
    }
     public List<StudentResponse> getAdultStudents(int age)
    {
        return studentRepository.findAdultStudents(age)
        .stream()
        .map(this::convertToStudentResponse)
        .toList();
    }
     public List<StudentResponse> getStudentsByCourseName(String course)
    {
        return studentRepository.findByCourse(course)
        .stream()
        .map(this::convertToStudentResponse)
        .toList();
    }
    public List<StudentResponse> getStudentsByName(String name)
    {
        return studentRepository.findByName(name)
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
    
    public List<StudentResponse> getStudentsSortedByAge(){
        Sort sort=Sort.by("age").descending()
        .and(Sort.by("name").ascending());
        return studentRepository.findAll(sort)
        .stream()
        .map(this::convertToStudentResponse)
        .toList();
    }


    public StudentResponse convertToStudentResponse(Student student) {
        StudentResponse response = new StudentResponse();
        response.setId(student.getId());
        response.setName(student.getName());
        response.setCourse(student.getCourse());
        response.setAge(student.getAge());
        if (student.getDepartment() != null) {
            response.setDepartmentId(student.getDepartment().getId());
            response.setDepartmentName(student.getDepartment().getName());
        }       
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

    Logger log=LoggerFactory.getLogger(StudentService.class);
}