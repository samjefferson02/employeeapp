package com.microservices.employeeapp.dto;

import lombok.Data;

@Data
public class DepartmentDTO
{
    private int departmentId;
    private String departmentName;
    private String location;
}
