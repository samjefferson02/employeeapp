package com.microservices.employeeapp.controller;

import com.microservices.employeeapp.model.Employee;
import com.microservices.employeeapp.response.EmployeeResponse;
import com.microservices.employeeapp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController
{
    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<Employee>> getEmployees()
    {
       return employeeService.getAllEmployees();
    }

    @GetMapping("/{empId}")
    public ResponseEntity<Employee> getEmployee(@PathVariable int empId)
    {
        return employeeService.getEmployeeById(empId);
    }

    @GetMapping("search{firstName}")
    public ResponseEntity<List<Employee>> getByFirstName(@RequestParam String firstName) {
        return employeeService.getEmployeesByFirstName(firstName);
    }

    @PostMapping("/addEmployee")
    public ResponseEntity<List<Employee>> createEmployee(@RequestBody List<Employee> employees)
    {
        return employeeService.addNewEmployees(employees);
    }

    @DeleteMapping("/deleteEmployee/{empId}")
    public ResponseEntity<?> deleteEmployee(@PathVariable int empId)
    {
        return employeeService.deleteEmployeeById(empId);
    }

    @PutMapping("/updateEmployee/{empId}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int empId,@RequestBody Employee updatedEmployeeData)
    {
        return employeeService.updateEmployeeById(empId,updatedEmployeeData);
    }

    @PatchMapping("/updateEmployeeData/{empId}")
    public ResponseEntity<Employee> updatePartialEmployee(@PathVariable int empId,@RequestBody Employee updatedEmployeeData)
    {
        return employeeService.updatePartialEmployeeById(empId,updatedEmployeeData);
    }

    @GetMapping("/employees/{id}/details")
    public ResponseEntity<EmployeeResponse> getEmployeeDetails(@PathVariable int id) {
        return employeeService.getEmployeeWithDepartment(id);
    }

}
