package com.example.RDS.service;

import com.example.RDS.dto.EmployeeDTO;
import com.example.RDS.entity.Employee;
import com.example.RDS.repo.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepo employeeRepo;

    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public Employee addEmployee(EmployeeDTO employeeDTO) {
        Employee employee = new Employee();
        employee.setName(employeeDTO.getName());
        employee.setSalary(employeeDTO.getSalary());
        employeeRepo.save(employee);
        return employee;
    }

    public List<Employee> getAllEmployee(){
        return employeeRepo.findAll();
    }

}
