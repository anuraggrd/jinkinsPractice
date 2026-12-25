
package com.learning.employeemanagement.mapper;

import com.learning.employeemanagement.dto.EmployeeRequest;
import com.learning.employeemanagement.dto.EmployeeResponse;
import com.learning.employeemanagement.entity.Employee;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeMapperTest {

    private final EmployeeMapper employeeMapper = new EmployeeMapper();

    // Test 1: Convert EmployeeRequest to Employee Entity
    @Test
    void shouldConvertRequestToEntity() {

        // Arrange
        EmployeeRequest request = new EmployeeRequest();
        request.setFirstName("Anurag");
        request.setLastName("Gupta");
        request.setEmail("anurag@example.com");
        request.setDepartment("Engineering");
        request.setSalary(new BigDecimal("85000"));

        // Act
        Employee employee = employeeMapper.toEntity(request);

        // Assert
        assertNotNull(employee);
        assertEquals("Anurag", employee.getFirstName());
        assertEquals("Gupta", employee.getLastName());
        assertEquals("anurag@example.com", employee.getEmail());
        assertEquals("Engineering", employee.getDepartment());
        assertEquals(new BigDecimal("85000"), employee.getSalary());
    }

    // Test 2: Convert Employee Entity to EmployeeResponse
    @Test
    void shouldConvertEntityToResponse() {

        // Arrange
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setFirstName("Anurag");
        employee.setLastName("Gupta");
        employee.setEmail("anurag@example.com");
        employee.setDepartment("Engineering");
        employee.setSalary(new BigDecimal("85000"));

        // Act
        EmployeeResponse response = employeeMapper.toResponse(employee);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Anurag", response.firstName());
        assertEquals("Gupta", response.lastName());
        assertEquals("anurag@example.com", response.email());
        assertEquals("Engineering", response.department());
        assertEquals(new BigDecimal("85000"), response.salary());
    }

    // Test 3: Update existing Employee Entity
    @Test
    void shouldUpdateExistingEntity() {

        // Arrange
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setFirstName("Anurag");
        employee.setLastName("Gupta");
        employee.setEmail("anurag@example.com");
        employee.setDepartment("Engineering");
        employee.setSalary(new BigDecimal("85000"));

        EmployeeRequest request = new EmployeeRequest();
        request.setFirstName("Anurag");
        request.setLastName("Gupta");
        request.setEmail("anurag@example.com");
        request.setDepartment("Platform Engineering");
        request.setSalary(new BigDecimal("95000"));

        // Act
        employeeMapper.updateEntity(employee, request);

        // Assert
        assertEquals(1L, employee.getId());
        assertEquals("Anurag", employee.getFirstName());
        assertEquals("Platform Engineering", employee.getDepartment());
        assertEquals(new BigDecimal("95000"), employee.getSalary());
    }
}
