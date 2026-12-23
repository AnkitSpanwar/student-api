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
import org.springframework.security.access.prepost.PreAuthorize;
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
import com.ankit.student_api.mapper.CourseMapper;
import com.ankit.student_api.mapper.StudentMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
@RequiredArgsConstructor
@Service
public class StudentService{
    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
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
        return StudentMapper.toResponse(savedStudent);
    }


    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<StudentResponse> getAllStudents(){
         log.info("Fetching all students");
        return studentRepository.findAll()
        .stream()
        .map(StudentMapper::toResponse)
        .toList();
    }
    @PreAuthorize("hasRole('ADMIN')")
    public List<StudentResponse> getAllStudentsWithDepartments(){
        return studentRepository.findAllWithDepartment()
        .stream()
        .map(StudentMapper::toResponse)
        .toList();
    }

    @PreAuthorize("hasRole('ADMIN')")
    public Page<StudentResponse> getStudentsPaginated(int page, int size)
    {
        Pageable pageable=PageRequest.of(page,size);
        Page<Student> studentPage=studentRepository.findAll(pageable);
        return studentPage.map(StudentMapper::toResponse);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public Page<StudentResponse> getStudentsPaginatedAndSorted(int page, int size)
    {
        Pageable pageable = PageRequest.of(page,size,Sort.by("age").descending().and(Sort.by("id").ascending()));
        Page<Student> studentPage =studentRepository.findAll(pageable);
        return studentPage.map(StudentMapper::toResponse);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public List<StudentResponse> getStudentsByAgeGreaterThan(int age)
    {
        return studentRepository.findByAgeGreaterThan(age)
        .stream()
        .map(StudentMapper::toResponse)
        .toList();
    }
    public List<StudentResponse> getStudentsByNativeAge(int age)
    {
        return studentRepository.findStudentByNativeAge(age)
        .stream()
        .map(StudentMapper::toResponse)
        .toList();
    }
     public List<StudentResponse> getAdultStudents(int age)
    {
        return studentRepository.findAdultStudents(age)
        .stream()
        .map(StudentMapper::toResponse)
        .toList();
    }
     public List<StudentResponse> getStudentsByCourseName(String course)
    {
        return studentRepository.findByCourse(course)
        .stream()
        .map(StudentMapper::toResponse)
        .toList();
    }
    @PreAuthorize("hasRole('ADMIN')")
    public List<StudentResponse> getStudentsByName(String name)
    {
        return studentRepository.findByName(name)
        .stream()
        .map(StudentMapper::toResponse)
        .toList();
    }

    @PreAuthorize("hasRole('ADMIN')")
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
        return StudentMapper.toResponse(savedStudent);
    }
     public void deleteStudent(Long id){
        Student student =studentRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));
        studentRepository.delete(student);

    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
     public StudentResponse getStudentById(Long id) {
        Student student= studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));
                return StudentMapper.toResponse(student);
    }
    
    public List<StudentResponse> getStudentsSortedByAge(){
        Sort sort=Sort.by("age").descending()
        .and(Sort.by("name").ascending());
        return studentRepository.findAll(sort)
        .stream()
        .map(StudentMapper::toResponse)
        .toList();
    }

}