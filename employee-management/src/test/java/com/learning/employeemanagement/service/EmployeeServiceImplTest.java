
package com.learning.employeemanagement.service;

import com.learning.employeemanagement.dto.EmployeeRequest;
import com.learning.employeemanagement.dto.EmployeeResponse;
import com.learning.employeemanagement.entity.Employee;
import com.learning.employeemanagement.mapper.EmployeeMapper;
import com.learning.employeemanagement.repository.EmployeeRepository;
import com.learning.employeemanagement.service.impl.EmployeeServiceImpl;
import com.learning.employeemanagement.exception.EmployeeNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    // Tests will go here
	@Test
	void shouldUpdateEmployee() {
	
		EmployeeRequest request = new EmployeeRequest();
		request.setFirstName("Anurag");
		request.setLastName("Gupta");
		request.setEmail("anurag@example.com");
		request.setDepartment("Platform Engineering");
		request.setSalary(new BigDecimal("95000"));
	
		Employee employee = new Employee();
		employee.setId(1L);
	
		EmployeeResponse response = new EmployeeResponse(
				1L, "Anurag", "Gupta",
				"anurag@example.com", "Platform Engineering",
				new BigDecimal("95000")
		);
	
		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
		when(employeeRepository.save(employee)).thenReturn(employee);
		when(employeeMapper.toResponse(employee)).thenReturn(response);
	
		EmployeeResponse result = employeeService.updateEmployee(1L, request);
	
		assertEquals("Platform Engineering", result.department());
		assertEquals(new BigDecimal("95000"), result.salary());
	
		verify(employeeRepository).findById(1L);
		verify(employeeMapper).updateEntity(employee, request);
		verify(employeeRepository).save(employee);
	}

	@Test
	void shouldDeleteEmployee() {
	
		Employee employee = new Employee();
		employee.setId(1L);
	
		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
	
		employeeService.deleteEmployee(1L);
	
		verify(employeeRepository).findById(1L);
		verify(employeeRepository).delete(employee);
	}
	@Test
	void shouldThrowExceptionWhenEmployeeNotFound() {
	
		when(employeeRepository.findById(999L)).thenReturn(Optional.empty());
	
		EmployeeNotFoundException exception = assertThrows(
				EmployeeNotFoundException.class,
				() -> employeeService.getEmployeeById(999L)
		);
	
		assertEquals("Employee not found with ID: 999", exception.getMessage());
	
		verify(employeeRepository).findById(999L);
	}
	@Test
	void shouldThrowExceptionWhenUpdatingNonExistingEmployee() {

	    // Arrange
	    Long employeeId = 999L;

	    EmployeeRequest request = new EmployeeRequest();
	    request.setFirstName("Anurag");
	    request.setLastName("Gupta");
	    request.setEmail("anurag@example.com");
	    request.setDepartment("Engineering");
	    request.setSalary(new BigDecimal("85000"));

	    when(employeeRepository.findById(employeeId))
	            .thenReturn(Optional.empty());

	    // Act and Assert
	    EmployeeNotFoundException exception = assertThrows(
	            EmployeeNotFoundException.class,
	            () -> employeeService.updateEmployee(employeeId, request)
	    );

	    assertEquals(
	            "Employee not found with ID: 999",
	            exception.getMessage()
	    );

	    // Verify
	    verify(employeeRepository).findById(employeeId);
	    verify(employeeRepository, never()).save(any(Employee.class));
	}
	
	@Test
	void shouldThrowExceptionWhenDeletingNonExistingEmployee() {

	    // Arrange
	    Long employeeId = 999L;

	    when(employeeRepository.findById(employeeId))
	            .thenReturn(Optional.empty());

	    // Act and Assert
	    EmployeeNotFoundException exception = assertThrows(
	            EmployeeNotFoundException.class,
	            () -> employeeService.deleteEmployee(employeeId)
	    );

	    assertEquals(
	            "Employee not found with ID: 999",
	            exception.getMessage()
	    );

	    // Verify
	    verify(employeeRepository).findById(employeeId);
	    verify(employeeRepository, never()).delete(any(Employee.class));
	}
	
	@Test
	void shouldReturnEmptyListWhenNoEmployeesExist() {

	    // Arrange
	    when(employeeRepository.findAll())
	            .thenReturn(List.of());

	    // Act
	    List<EmployeeResponse> result = employeeService.getAllEmployees();

	    // Assert
	    assertNotNull(result);
	    assertTrue(result.isEmpty());

	    // Verify
	    verify(employeeRepository).findAll();
	}
	
	@Test
	void shouldCreateEmployee() {

	    // Arrange
	    EmployeeRequest request = new EmployeeRequest();
	    request.setFirstName("Anurag");
	    request.setLastName("Gupta");
	    request.setEmail("anurag@example.com");
	    request.setDepartment("Engineering");
	    request.setSalary(new BigDecimal("85000"));

	    Employee employee = new Employee();
	    employee.setId(1L);

	    EmployeeResponse response = new EmployeeResponse(
	            1L,
	            "Anurag",
	            "Gupta",
	            "anurag@example.com",
	            "Engineering",
	            new BigDecimal("85000")
	    );

	    when(employeeMapper.toEntity(request)).thenReturn(employee);
	    when(employeeRepository.save(employee)).thenReturn(employee);
	    when(employeeMapper.toResponse(employee)).thenReturn(response);

	    // Act
	    EmployeeResponse result = employeeService.createEmployee(request);

	    // Assert
	    assertNotNull(result);
	    assertEquals(1L, result.id());
	    assertEquals("Anurag", result.firstName());

	    // Verify
	    verify(employeeMapper).toEntity(request);
	    verify(employeeRepository).save(employee);
	    verify(employeeMapper).toResponse(employee);
	}
	
	@Test
	void shouldReturnAllEmployees() {

	    // Arrange
	    Employee employee = new Employee();
	    employee.setId(1L);

	    EmployeeResponse response = new EmployeeResponse(
	            1L,
	            "Anurag",
	            "Gupta",
	            "anurag@example.com",
	            "Engineering",
	            new BigDecimal("85000")
	    );

	    when(employeeRepository.findAll())
	            .thenReturn(List.of(employee));

	    when(employeeMapper.toResponse(employee))
	            .thenReturn(response);

	    // Act
	    List<EmployeeResponse> result = employeeService.getAllEmployees();

	    // Assert
	    assertNotNull(result);
	    assertEquals(1, result.size());
	    assertEquals("Anurag", result.get(0).firstName());

	    // Verify
	    verify(employeeRepository).findAll();
	    verify(employeeMapper).toResponse(employee);
	}
	
	@Test
	void shouldReturnEmployeeById() {

	    // Arrange
	    Employee employee = new Employee();
	    employee.setId(1L);

	    EmployeeResponse response = new EmployeeResponse(
	            1L,
	            "Anurag",
	            "Gupta",
	            "anurag@example.com",
	            "Engineering",
	            new BigDecimal("85000")
	    );

	    when(employeeRepository.findById(1L))
	            .thenReturn(Optional.of(employee));

	    when(employeeMapper.toResponse(employee))
	            .thenReturn(response);

	    // Act
	    EmployeeResponse result = employeeService.getEmployeeById(1L);

	    // Assert
	    assertNotNull(result);
	    assertEquals(1L, result.id());
	    assertEquals("Anurag", result.firstName());

	    // Verify
	    verify(employeeRepository).findById(1L);
	    verify(employeeMapper).toResponse(employee);
	}
}
