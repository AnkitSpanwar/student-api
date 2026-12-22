package com.ankit.student_api.controller;

import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.server.ResponseStatusException;

import com.ankit.student_api.dto.StudentRequest;
import com.ankit.student_api.service.StudentService;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import com.ankit.student_api.model.Student;
import com.ankit.student_api.mapper.StudentMapper;
import com.ankit.student_api.dto.StudentResponse;
import com.ankit.student_api.AppInfo;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.mockito.Mockito.when;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {


    @MockitoBean
    private StudentService studentService;

    @MockitoBean
    private AppInfo appInfo;



    @Autowired
    private MockMvc mockMvc;
    

    @Test
    void testStudentById() throws Exception
    {
        StudentResponse response= new StudentResponse();
        response.setId(1L);
        response.setAge(18);
        response.setName("Rahul");

        when(studentService.getStudentById(1L))
        .thenReturn(response);

        mockMvc.perform(get("/students/1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1L))
        .andExpect(jsonPath("$.name").value("Rahul"))
        .andExpect(jsonPath("$.age").value(18));

        verify(studentService).getStudentById(1L);

    }

    @Test
    void testCreateStudent() throws Exception
    {
        StudentResponse response= new StudentResponse();
        response.setId(1L);
        response.setAge(18);
        response.setName("Rahul");

        when(studentService.createStudent(any(StudentRequest.class)))
        .thenReturn(response);

        mockMvc.perform(post("/students")
        .contentType(MediaType.APPLICATION_JSON)
        .content("""
                    {
            "name": "Rahul",
            "age": 18,
            "course": "Computer Science",
            "departmentId": 1,
            "courseIds": [1, 2]
        }
            """
        ))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.id").value(1L))
        .andExpect(jsonPath("$.name").value("Rahul"))
        .andExpect(jsonPath("$.age").value(18));

        verify(studentService,times(1)).createStudent(any(StudentRequest.class));

    }
    @Test
    void testCreateStudentInvalidRequest() throws Exception
    {

        mockMvc.perform(post("/students")
        .contentType(MediaType.APPLICATION_JSON)
        .content("""
                    {
            "name": "",
            "age": 18,
            "course": "Computer Science",
            "departmentId": 1,
            "courseIds": [1, 2]
        }
            """
        ))
        .andExpect(status().isBadRequest());

        verify(studentService,never()).createStudent(any(StudentRequest.class));

    }

    @Test
    void testGetStudentByIdNotFound() throws Exception{
       when(studentService.getStudentById(99L))
        .thenThrow(new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Student not found"));

            
        mockMvc.perform(get("/students/99"))
            .andExpect(status().isNotFound());

        verify(studentService,times(1)).getStudentById(99L);



    }


}
