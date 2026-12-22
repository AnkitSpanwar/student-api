package com.ankit.student_api.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import com.ankit.student_api.model.User;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.ankit.student_api.model.Course;
import com.ankit.student_api.model.Department;
import com.ankit.student_api.model.Role;
import com.ankit.student_api.model.Student;
import com.ankit.student_api.repository.CourseRepository;
import com.ankit.student_api.repository.DepartmentRepository;
import com.ankit.student_api.repository.StudentRepository;
import com.ankit.student_api.repository.UserRepository;
import com.ankit.student_api.service.JwtService;

import jakarta.persistence.EntityManager;

import org.springframework.jdbc.core.JdbcTemplate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.hibernate.annotations.Audited;

import org.springframework.test.web.servlet.MvcResult;

import com.jayway.jsonpath.JsonPath;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class StudentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private EntityManager entityManager;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;

    @Test
    void testDatabaseConnection(){

        String db_name=jdbcTemplate.queryForObject(
            "SELECT DATABASE()", String.class
        );

        assertEquals("student_api_test",db_name);
    }

    @Test
    @Transactional
    void testDepartmentPersistence(){

        Department department = new Department();
        department.setName("Test Engineering");
        departmentRepository.save(department);
        entityManager.flush();
        entityManager.clear();

        Department retrieved=departmentRepository.findById(department.getId())
            .orElseThrow();
        assertEquals("Test Engineering", retrieved.getName());
    }

    @Test
    @Transactional
    void testCreateStudentIntegration() throws Exception{

        Department department= new Department();
        Course course= new Course();
        department.setName("Test Engineering");
        course.setCourseName("Test Java");
        departmentRepository.save(department);
        courseRepository.save(course);
        Long departmentId=department.getId();
        Long courseId=course.getCourseId();
        String message="""
        {
        "name": "%s",
        "age": %d,
        "departmentId": %d,
        "courseIds": [%d],
        "course":"Computer Science"
        }   
        """;
        User user=new User();
       	user.setUsername("IntegrationAdmin");
        String pass="ankit12*****";
        user.setPassword(passwordEncoder.encode(pass));
        user.setRole(Role.ADMIN);
        userRepository.save(user);
        String jwtToken=jwtService.generateJwtToken(user.getUsername());
        MvcResult result =  mockMvc.perform(post("/students")
        .header("Authorization", "Bearer " + jwtToken)
        .contentType(MediaType.APPLICATION_JSON)
        .content(
           message.formatted("Rahul",18,departmentId,courseId)
        ))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.name").value("Rahul"))
        .andReturn();

        String responseBody=result.getResponse().getContentAsString();
        System.out.println(responseBody);

        Number id=JsonPath.read(responseBody,"$.id");
        entityManager.flush();
        entityManager.clear();

        Student retrieved= studentRepository.findById(id.longValue())
        .orElseThrow();
        assertEquals("Rahul",retrieved.getName());
        assertEquals(18,retrieved.getAge());
        assertEquals(departmentId,retrieved.getDepartment().getId());
        assertEquals(1,retrieved.getCourses().size());
        assertEquals(courseId,retrieved.getCourses().get(0).getCourseId());

    }
    
}
