package com.microservices.employeeapp.controller;

import com.microservices.employeeapp.model.Employee;
import com.microservices.employeeapp.response.EmployeeResponse;
import com.microservices.employeeapp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController
{
    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{empId}")
    public ResponseEntity<Employee> getEmployee(@PathVariable("empId") int empId) {
        Employee employee = employeeService.getEmployeeById(empId);
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Employee>> getEmployeeByFirstName(@RequestParam("firstName") String firstName) {
        List<Employee> employees = employeeService.getEmployeesByFirstName(firstName);
        return ResponseEntity.ok(employees);
    }

    @PostMapping
    public ResponseEntity<List<Employee>> addEmployee(@RequestBody List<Employee> employees)
    {
        List<Employee> created = employeeService.addNewEmployees(employees);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{empId}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable int empId)
    {
        employeeService.deleteEmployeeById(empId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{empId}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable("empId") int empId,@RequestBody Employee updatedEmployeeData)
    {
        Employee updated = employeeService.updateEmployeeById(empId,updatedEmployeeData);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/{empId}")
    public ResponseEntity<Employee> partialUpdateEmployee(@PathVariable("empId") int empId,@RequestBody Employee updatedEmployeeData)
    {
        Employee updated = employeeService.partialUpdateEmployee(empId,updatedEmployeeData);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{empId}/details")
    public ResponseEntity<EmployeeResponse> getEmployeeDetails(@PathVariable("empId") int empId)
    {
        EmployeeResponse response = employeeService.getEmployeeWithDepartment(empId);
        return ResponseEntity.ok(response);
    }

}
