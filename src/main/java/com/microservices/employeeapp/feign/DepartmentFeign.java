package com.microservices.employeeapp.feign;

import com.microservices.employeeapp.config.FeignConfig;
import com.microservices.employeeapp.dto.DepartmentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "DEPARTMENTAPP", configuration = FeignConfig.class)
public interface DepartmentFeign
{
    @GetMapping("/departments/{deptId}")
    public DepartmentDTO getDepartmentById(@PathVariable int deptId);
}
