package com.example.ems.service;

import com.example.ems.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService
{
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
    EmployeeDTO getEmployeeById(Long id);

    List<EmployeeDTO> getAllEmployee();
}
