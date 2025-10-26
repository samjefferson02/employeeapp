package com.microservices.employeeapp.service;

import com.microservices.employeeapp.dto.DepartmentDTO;
import com.microservices.employeeapp.exception.EmployeeNotFoundException;
import com.microservices.employeeapp.feign.DepartmentFeign;
import com.microservices.employeeapp.model.Employee;
import com.microservices.employeeapp.repo.EmployeeRepo;
import com.microservices.employeeapp.response.EmployeeResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmployeeService
{
    private final EmployeeRepo employeeRepo;
    private final DepartmentFeign departmentFeign;

    public EmployeeService(EmployeeRepo employeeRepo, DepartmentFeign departmentFeign) {
        this.employeeRepo = employeeRepo;
        this.departmentFeign = departmentFeign;
    }

    public List<Employee> getAllEmployees()
    {
        return employeeRepo.findAll();
    }

    public Employee getEmployeeById(int empId)
    {
        return employeeRepo.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + empId));
    }

    public List<Employee> addNewEmployees(List<Employee> employees)
    {
        return employeeRepo.saveAll(employees);
    }

    public void deleteEmployeeById(int empId)
    {
        if (!employeeRepo.existsById(empId))
        {
            throw new EmployeeNotFoundException("Employee not found with id: " + empId);
        }
        employeeRepo.deleteById(empId);
    }

    public Employee updateEmployeeById(int empId, Employee updatedEmployeeData)
    {
        Employee existingEmployee = employeeRepo.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + empId));

        // Update fields
        existingEmployee.setFirstName(updatedEmployeeData.getFirstName());
        existingEmployee.setLastName(updatedEmployeeData.getLastName());
        existingEmployee.setSalary(updatedEmployeeData.getSalary());
        existingEmployee.setDepartmentId(updatedEmployeeData.getDepartmentId());
        existingEmployee.setEmail(updatedEmployeeData.getEmail());
        existingEmployee.setPhoneNumber(updatedEmployeeData.getPhoneNumber());
        existingEmployee.setUpdatedAt(LocalDate.now());

        return employeeRepo.save(existingEmployee);
    }

    public Employee partialUpdateEmployee(int empId, Employee updatePartialEmployee)
    {
        Employee existingEmployee = employeeRepo.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + empId));

        if (updatePartialEmployee.getFirstName() != null)
        {
            existingEmployee.setFirstName(updatePartialEmployee.getFirstName());
        }
        if (updatePartialEmployee.getLastName() != null)
        {
            existingEmployee.setLastName(updatePartialEmployee.getLastName());
        }
        if (updatePartialEmployee.getEmail() != null)
        {
            existingEmployee.setEmail(updatePartialEmployee.getEmail());
        }
        if (updatePartialEmployee.getPhoneNumber() != null)
        {
            existingEmployee.setPhoneNumber(updatePartialEmployee.getPhoneNumber());
        }
        if (updatePartialEmployee.getSalary() > 0)
        {
            existingEmployee.setSalary(updatePartialEmployee.getSalary());
        }
        if (updatePartialEmployee.getHireDate() != null)
        {
            existingEmployee.setHireDate(updatePartialEmployee.getHireDate());
        }
        // For departmentId, we'll update it if it's present in the update request
        // We can check this by comparing with the default value in the new object
        if (updatePartialEmployee.getDepartmentId() != 0)
        {
            existingEmployee.setDepartmentId(updatePartialEmployee.getDepartmentId());
        }
        existingEmployee.setUpdatedAt(LocalDate.now());

        return employeeRepo.save(existingEmployee);
    }

    public List<Employee> getEmployeesByFirstName(String firstName)
    {
        return employeeRepo.findByFirstNameLike("%" + firstName + "%");
    }

    public EmployeeResponse getEmployeeWithDepartment(Integer empId)
    {
        Employee employee = employeeRepo.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + empId));

        DepartmentDTO departmentDTO = departmentFeign.getDepartmentById(employee.getDepartmentId());
        return new EmployeeResponse(employee, departmentDTO);
    }

     /*RestTemplate code
    public ResponseEntity<EmployeeResponse> getEmployeeWithDepartment(Integer empId)
    {
        Employee employee = employeeRepo.findById(empId).orElseThrow(() -> new RuntimeException("Employee Not Found"));

        //Calling the controller URL
        DepartmentDTO departmentDTO = restTemplate.getForObject("http://localhost:8082/departments/"+ employee.getDepartmentId(),
                DepartmentDTO.class);

        EmployeeResponse response = new EmployeeResponse(employee, departmentDTO);
        return ResponseEntity.ok(response);
    }
    */
}
