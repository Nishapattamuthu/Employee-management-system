package com.nisha.employee_service.mapper;

import com.nisha.employee_service.dto.EmployeeRequestDTO;
import com.nisha.employee_service.dto.EmployeeResponseDTO;
import com.nisha.employee_service.entity.Employee;

public class EmployeeMapper {

    // Request DTO to Entity
    public static Employee toEntity(EmployeeRequestDTO dto) {

        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());

        return employee;
    }

    // Entity to Response DTO
    public static EmployeeResponseDTO toResponseDTO(Employee employee) {

        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getSalary()
        );
    }
}