
package com.learning.employeemanagement.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.beanvalidation.SpringValidatorAdapter;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.core.MethodParameter;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import com.learning.employeemanagement.dto.EmployeeRequest;
import com.learning.employeemanagement.controller.EmployeeController;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    // Test 1: Employee Not Found - 404
    @Test
    void shouldReturn404WhenEmployeeNotFound() {

        // Arrange
        EmployeeNotFoundException exception =
                new EmployeeNotFoundException(999L);

        // Act
        ResponseEntity<Map<String, String>> response =
                handler.handleNotFound(exception);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());

        assertNotNull(response.getBody());

        assertEquals(
                "Employee not found with ID: 999",
                response.getBody().get("error")
        );
    }

    // Test 2: Validation Error - 400
    @Test
    void shouldReturn400WhenValidationFails() throws Exception {

        // Arrange
        Validator validator = Validation
                .buildDefaultValidatorFactory()
                .getValidator();

        SpringValidatorAdapter springValidator =
                new SpringValidatorAdapter(validator);

        EmployeeRequest request = new EmployeeRequest();
        request.setFirstName("");
        request.setLastName("Gupta");
        request.setEmail("invalid-email");
        request.setDepartment("Engineering");

        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(request, "request");

        springValidator.validate(request).forEach(violation ->
                bindingResult.addError(new FieldError(
                        "request",
                        violation.getPropertyPath().toString(),
                        violation.getMessage()
                ))
        );

        MethodParameter parameter =
                new MethodParameter(
                        EmployeeController.class.getDeclaredMethod(
                                "createEmployee",
                                EmployeeRequest.class
                        ), 0
                );

        MethodArgumentNotValidException exception =
                new MethodArgumentNotValidException(
                        parameter,
                        bindingResult
                );

        // Act
        ResponseEntity<Map<String, String>> response =
                handler.handleValidation(exception);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        assertNotNull(response.getBody());

        assertTrue(response.getBody().containsKey("error"));

        assertTrue(response.getBody().get("error").contains("firstName"));

        assertTrue(response.getBody().get("error").contains("email"));
    }
}
