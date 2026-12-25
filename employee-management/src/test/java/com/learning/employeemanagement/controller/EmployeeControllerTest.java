
package com.learning.employeemanagement.controller;

import com.learning.employeemanagement.dto.EmployeeResponse;
import com.learning.employeemanagement.service.EmployeeService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    // 1. Create Employee - POST
    @Test
    void shouldCreateEmployee() throws Exception {

        EmployeeResponse response = new EmployeeResponse(
                1L,
                "Anurag",
                "Gupta",
                "anurag@example.com",
                "Engineering",
                new BigDecimal("85000")
        );

        when(employeeService.createEmployee(any()))
                .thenReturn(response);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "Anurag",
                                    "lastName": "Gupta",
                                    "email": "anurag@example.com",
                                    "department": "Engineering",
                                    "salary": 85000.00
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Anurag"))
                .andExpect(jsonPath("$.lastName").value("Gupta"))
                .andExpect(jsonPath("$.email").value("anurag@example.com"))
                .andExpect(jsonPath("$.department").value("Engineering"))
                .andExpect(jsonPath("$.salary").value(85000.00));

        verify(employeeService).createEmployee(any());
    }

    // 2. Get All Employees - GET
    @Test
    void shouldReturnAllEmployees() throws Exception {

        EmployeeResponse response = new EmployeeResponse(
                1L,
                "Anurag",
                "Gupta",
                "anurag@example.com",
                "Engineering",
                new BigDecimal("85000")
        );

        when(employeeService.getAllEmployees())
                .thenReturn(List.of(response));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].firstName").value("Anurag"))
                .andExpect(jsonPath("$[0].lastName").value("Gupta"))
                .andExpect(jsonPath("$[0].email").value("anurag@example.com"))
                .andExpect(jsonPath("$[0].department").value("Engineering"))
                .andExpect(jsonPath("$[0].salary").value(85000.00));

        verify(employeeService).getAllEmployees();
    }

    // 3. Get Employee By ID - GET
    @Test
    void shouldReturnEmployeeById() throws Exception {

        EmployeeResponse response = new EmployeeResponse(
                1L,
                "Anurag",
                "Gupta",
                "anurag@example.com",
                "Engineering",
                new BigDecimal("85000")
        );

        when(employeeService.getEmployeeById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Anurag"))
                .andExpect(jsonPath("$.email").value("anurag@example.com"));

        verify(employeeService).getEmployeeById(1L);
    }

    // 4. Update Employee - PUT
    @Test
    void shouldUpdateEmployee() throws Exception {

        EmployeeResponse response = new EmployeeResponse(
                1L,
                "Anurag",
                "Gupta",
                "anurag@example.com",
                "Platform Engineering",
                new BigDecimal("95000")
        );

        when(employeeService.updateEmployee(eq(1L), any()))
                .thenReturn(response);

        mockMvc.perform(put("/api/employees/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "Anurag",
                                    "lastName": "Gupta",
                                    "email": "anurag@example.com",
                                    "department": "Platform Engineering",
                                    "salary": 95000.00
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.department").value("Platform Engineering"))
                .andExpect(jsonPath("$.salary").value(95000.00));

        verify(employeeService).updateEmployee(eq(1L), any());
    }

    // 5. Delete Employee - DELETE
    @Test
    void shouldDeleteEmployee() throws Exception {

        mockMvc.perform(delete("/api/employees/1"))
                .andExpect(status().isNoContent());

        verify(employeeService).deleteEmployee(1L);
    }
}
