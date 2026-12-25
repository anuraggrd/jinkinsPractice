
package com.learning.employeemanagement.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeNotFoundExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {

        // Arrange
        Long employeeId = 999L;

        // Act
        EmployeeNotFoundException exception =
                new EmployeeNotFoundException(employeeId);

        // Assert
        assertNotNull(exception);

        assertEquals(
                "Employee not found with ID: 999",
                exception.getMessage()
        );
    }
}
