
package com.learning.employeemanagement.service.impl;

import com.learning.employeemanagement.dto.EmployeeRequest;
import com.learning.employeemanagement.dto.EmployeeResponse;
import com.learning.employeemanagement.entity.Employee;
import com.learning.employeemanagement.exception.EmployeeNotFoundException;
import com.learning.employeemanagement.mapper.EmployeeMapper;
import com.learning.employeemanagement.repository.EmployeeRepository;
import com.learning.employeemanagement.service.EmployeeService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeServiceImpl(
            EmployeeRepository repository,
            EmployeeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        Employee employee = mapper.toEntity(request);
        Employee saved = repository.save(employee);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAllEmployees() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = findEmployee(id);
        return mapper.toResponse(employee);
    }

    @Override
    public EmployeeResponse updateEmployee(
            Long id, EmployeeRequest request) {
        Employee employee = findEmployee(id);
        mapper.updateEntity(employee, request);
        Employee updated = repository.save(employee);
        return mapper.toResponse(updated);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = findEmployee(id);
        repository.delete(employee);
    }

    private Employee findEmployee(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }
}
