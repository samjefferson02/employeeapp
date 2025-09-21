package com.microservices.employeeapp.response;

import com.microservices.employeeapp.dto.DepartmentDTO;
import com.microservices.employeeapp.model.Employee;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeResponse
{
    private Employee employee;
    private DepartmentDTO departmentDTO;
}
