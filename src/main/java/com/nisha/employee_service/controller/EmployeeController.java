
package com.nisha.employee_service.controller;

import com.nisha.employee_service.dto.EmployeeRequestDTO;
import com.nisha.employee_service.dto.EmployeeResponseDTO;
import com.nisha.employee_service.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Create Employee - ADMIN only
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public EmployeeResponseDTO createEmployee(
            @Valid @RequestBody EmployeeRequestDTO employeeDTO) {
        return employeeService.saveEmployee(employeeDTO);
    }

    // Get All Employees - ADMIN and EMPLOYEE
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public List<EmployeeResponseDTO> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // Get Employee By ID - ADMIN and EMPLOYEE
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public EmployeeResponseDTO getEmployeeById(
            @PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    // Update Employee - ADMIN only
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public EmployeeResponseDTO updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO employeeDTO) {
        return employeeService.updateEmployee(id, employeeDTO);
    }

    // Delete Employee - ADMIN only
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}