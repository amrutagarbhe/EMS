package com.example.ems.service.Impl;

import com.example.ems.dto.EmployeeDTO;
import com.example.ems.entity.Employee;
import com.example.ems.exception.ResourceNotFoundException;
import com.example.ems.mapper.EmployeeMapper;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl  implements EmployeeService {

    EmployeeRepository employeeRepository;
    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO)
    {
        Employee Emp = EmployeeMapper.mapToEmployee(employeeDTO);
        Employee savedEmp = employeeRepository.save(Emp);
       return EmployeeMapper.mapToEmployeeDto(savedEmp);
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id)
    {
        Employee employeeById=
                employeeRepository.findById(id)
                        .orElseThrow(()-> new ResourceNotFoundException("Employee not exists with given Id"));

        return EmployeeMapper.mapToEmployeeDto(employeeById);

    }

    @Override
    public List<EmployeeDTO> getAllEmployee() {

       List<Employee> employeeList = employeeRepository.findAll();


        return employeeList.stream()
               .map((employee) -> EmployeeMapper.mapToEmployeeDto(employee))
               .collect(Collectors.toList());

    }
}
