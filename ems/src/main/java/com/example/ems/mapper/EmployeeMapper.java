package com.example.ems.mapper;

import com.example.ems.dto.EmployeeDTO;
import com.example.ems.entity.Employee;

public class EmployeeMapper
{
    public static EmployeeDTO mapToEmployeeDto(Employee emp)
    {
        return new EmployeeDTO(
                emp.getId(),
                emp.getFirstname(),
                emp.getLastname(),
                emp.getEmail()
        );

    }

    public static Employee mapToEmployee(EmployeeDTO empDto)
    {
        return new Employee(
                empDto.getID(),
                empDto.getFirstname(),
                empDto.getLastname(),
                empDto.getEmail()
        );
    }
}
