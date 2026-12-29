package com.nisha.employee_service.service;

import com.nisha.employee_service.dto.EmployeeRequestDTO;
import com.nisha.employee_service.dto.EmployeeResponseDTO;
import com.nisha.employee_service.entity.Employee;
import com.nisha.employee_service.exception.ResourceNotFoundException;
import com.nisha.employee_service.mapper.EmployeeMapper;
import com.nisha.employee_service.repository.EmployeeRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Create Employee
    public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO dto) {

        Employee employee = EmployeeMapper.toEntity(dto);

        Employee savedEmployee = employeeRepository.save(employee);

        return EmployeeMapper.toResponseDTO(savedEmployee);
    }

    // Get All Employees
    public List<EmployeeResponseDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(EmployeeMapper::toResponseDTO)
                .toList();
    }

    // Get Employee By ID
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with ID: " + id));

        return EmployeeMapper.toResponseDTO(employee);
    }

    // Update Employee
    public EmployeeResponseDTO updateEmployee(
            Long id, EmployeeRequestDTO dto) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with ID: " + id));

        existingEmployee.setName(dto.getName());
        existingEmployee.setEmail(dto.getEmail());
        existingEmployee.setDepartment(dto.getDepartment());
        existingEmployee.setSalary(dto.getSalary());

        Employee updatedEmployee =
                employeeRepository.save(existingEmployee);

        return EmployeeMapper.toResponseDTO(updatedEmployee);
    }

    // Delete Employee
    public void deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with ID: " + id));

        employeeRepository.delete(employee);
    }
}