package com.nisha.employee_service.service;

import com.nisha.employee_service.dto.EmployeeRequestDTO;
import com.nisha.employee_service.dto.EmployeeResponseDTO;
import com.nisha.employee_service.entity.Employee;
import com.nisha.employee_service.exception.ResourceNotFoundException;
import com.nisha.employee_service.repository.EmployeeRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee employee;
    private EmployeeRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        employee = new Employee();
        employee.setId(1L);
        employee.setName("Nisha");
        employee.setEmail("nisha@gmail.com");
        employee.setDepartment("IT");
        employee.setSalary(30000.0);

        requestDTO = new EmployeeRequestDTO();
        requestDTO.setName("Nisha");
        requestDTO.setEmail("nisha@gmail.com");
        requestDTO.setDepartment("IT");
        requestDTO.setSalary(30000.0);
    }

    @Test
    void testSaveEmployee() {
        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(employee);

        EmployeeResponseDTO result =
                employeeService.saveEmployee(requestDTO);

        assertNotNull(result);
        assertEquals("Nisha", result.getName());

        verify(employeeRepository, times(1))
                .save(any(Employee.class));
    }

    @Test
    void testGetAllEmployees() {
        when(employeeRepository.findAll())
                .thenReturn(List.of(employee));

        List<EmployeeResponseDTO> result =
                employeeService.getAllEmployees();

        assertEquals(1, result.size());
        assertEquals("Nisha", result.get(0).getName());
    }

    @Test
    void testGetEmployeeById() {
        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        EmployeeResponseDTO result =
                employeeService.getEmployeeById(1L);

        assertEquals("Nisha", result.getName());
    }

    @Test
    void testGetEmployeeByIdNotFound() {
        when(employeeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(99L));
    }

    @Test
    void testUpdateEmployee() {
        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(employee);

        EmployeeResponseDTO result =
                employeeService.updateEmployee(1L, requestDTO);

        assertNotNull(result);
        assertEquals("Nisha", result.getName());
    }

    @Test
    void testDeleteEmployee() {
        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository, times(1))
                .delete(employee);
    }

    @Test
    void testDeleteEmployeeNotFound() {
        when(employeeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> employeeService.deleteEmployee(99L));
    }
}