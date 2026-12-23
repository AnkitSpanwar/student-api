package com.ankit.student_api.controller;

import java.net.URI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.ankit.student_api.AppInfo;
import com.ankit.student_api.dto.StudentRequest;
import com.ankit.student_api.dto.StudentResponse;
import com.ankit.student_api.model.Student;
import com.ankit.student_api.service.StudentService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;


@SecurityRequirement(name="bearerAuth")
@Slf4j 
@RestController
public class StudentController {
    private final StudentService studentService;
    private final AppInfo appInfo;
    private final Environment environment;

    @GetMapping("/hello")
    public String hello() {
        return "hello from my student API!";
    }

    @Operation(
    summary = "Retrieve all students",
    description = "Returns a list of students available in the database"
    )
    @GetMapping("/students")
    public ResponseEntity<List<StudentResponse>>getAllStudents() {
        
         log.info("Fetching all students");
        return ResponseEntity.ok(studentService.getAllStudents());

    }

    @Operation(
    summary = "Retrieve all students with departments",
    description = "Returns a list of students with departments available in the database"
    )
    @GetMapping("/students-with-departments")
    public ResponseEntity<List<StudentResponse>>getAllStudentsWithDepartments() {
        return ResponseEntity.ok(studentService.getAllStudentsWithDepartments());
    }

    @Operation(
    summary = "Retrieve a particular student with ID",
    description = "Returns a student with a particular ID number"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200",description = "student retrieved successfully"),
        @ApiResponse(responseCode="401",description="Missing or invalid authentication"),
        @ApiResponse(responseCode="404",description="student not found with the provided ID")
    })
    @GetMapping("/students/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @Operation(
    summary = "Retrieve API app name and version",
    description = "Returns studentAPI's app name and version"
    )
    @GetMapping("/students/app-info")
    public ResponseEntity<Map<String,String>> getAppInfo() {
        Map<String,String> info= new HashMap<>();
        info.put("appName",appInfo.getAppName());
        info.put("appVersion",appInfo.getAppVersion());
        return ResponseEntity.ok(info);
    }
    
    @Operation(
    summary = "Create a student",
    description = "Create new student and their details"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "201",description = "student created successfully"),
        @ApiResponse(responseCode="400",description="Invalid request data"),
        @ApiResponse(responseCode="401",description="Missing or invalid authentication"),
        @ApiResponse(responseCode="403",description="User does not have ADMIN permissions"),
        @ApiResponse(responseCode="404",description="Course or department not found")
    })
    @PostMapping("/students")
    public ResponseEntity<StudentResponse> createStudent(@Valid @RequestBody StudentRequest studentRequest){ 
        log.info("Received student creation request");
        StudentResponse student=studentService.createStudent(studentRequest);
        URI location=ServletUriComponentsBuilder
        .fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(student.getId())
        .toUri();
        return ResponseEntity.created(location).body(student);
    }

    @GetMapping("/age-greater-than/{age}")
    public ResponseEntity<List<StudentResponse>> ageGreaterThan(@PathVariable int age) {
        return ResponseEntity.ok(studentService.getStudentsByAgeGreaterThan(age));
    }
     @GetMapping("/students/adults/{age}")
    public ResponseEntity<List<StudentResponse>> adultStudents(@PathVariable int age) {
        return ResponseEntity.ok(studentService.getAdultStudents(age));
    }
     @GetMapping("/find-by-course-name/{course}")
    public ResponseEntity<List<StudentResponse>> findByCourseName(@PathVariable String course) {
        return ResponseEntity.ok(studentService.getStudentsByCourseName(course));
    }
     @GetMapping("/find-by-student-name/{name}")
    public ResponseEntity<List<StudentResponse>> findByStudentName(@PathVariable String name) {
        return ResponseEntity.ok(studentService.getStudentsByName(name));
    }
     @GetMapping("/find-by-native-age/{age}")
    public ResponseEntity<List<StudentResponse>> findStudentByNativeAge(@PathVariable int age) {
        return ResponseEntity.ok(studentService.getStudentsByNativeAge(age));
    }
    @GetMapping("/students/page-{page}/size-{size}")
    public ResponseEntity<Page<StudentResponse>> getStudentsPaginated(@PathVariable int page, @PathVariable  int size){
        return ResponseEntity.ok(studentService.getStudentsPaginated(page, size));
    }
    @GetMapping("/students/sorted/page-{page}/size-{size}")
    public ResponseEntity<Page<StudentResponse>> getStudentsPaginatedAndSorted(@PathVariable int page, @PathVariable int size) {
        return ResponseEntity.ok(studentService.getStudentsPaginatedAndSorted(page, size));
    }
    @GetMapping("/students/sorted-by-age")
    public ResponseEntity<List<StudentResponse>> getStudentsSortedByAge(){
        return ResponseEntity.ok(studentService.getStudentsSortedByAge());
    }

    @GetMapping("/profile")
    public ResponseEntity<String> getActiveProfile() {
        return ResponseEntity.ok(
            Arrays.toString(environment.getActiveProfiles())
        );
    }

    
    @PutMapping("/students/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
         @PathVariable Long id,
         @RequestBody Student student) {
        
        return ResponseEntity.ok(studentService.updateStudent(id,student));
    }
    
    @ApiResponse(
        responseCode = "204",
        description = "student deleted successfully"
    )
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
    
    public StudentController(StudentService studentService,AppInfo appInfo,Environment environment){
        this.studentService=studentService;
        this.appInfo=appInfo;
        this.environment=environment;
    }       
}
