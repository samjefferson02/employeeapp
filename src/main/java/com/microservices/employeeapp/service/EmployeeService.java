package com.microservices.employeeapp.service;

import com.microservices.employeeapp.dto.DepartmentDTO;
import com.microservices.employeeapp.feign.DepartmentFeign;
import com.microservices.employeeapp.model.Employee;
import com.microservices.employeeapp.repo.EmployeeRepo;
import com.microservices.employeeapp.response.EmployeeResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService
{
    @Autowired
    private EmployeeRepo employeeRepo;

//    @Autowired
//    private RestTemplate restTemplate;

    @Autowired
    private DepartmentFeign departmentFeign;

    public ResponseEntity<List<Employee>> getAllEmployees()
    {
        List<Employee> allEmployees = employeeRepo.findAll();
        return new ResponseEntity<List<Employee>>(allEmployees,HttpStatus.OK);
    }

    public ResponseEntity<Employee>  getEmployeeById(int empId)
    {
        Employee employee = employeeRepo.findById(empId).orElse(new Employee());
        return new ResponseEntity<Employee>(employee,HttpStatus.OK);
    }

    public ResponseEntity<List<Employee>> addNewEmployees(List<Employee> employees)
    {
        List<Employee> newEmployees = employeeRepo.saveAll(employees);
        return new ResponseEntity<List<Employee>>(newEmployees,HttpStatus.CREATED);
    }

    public ResponseEntity<?> deleteEmployeeById(int empId)
    {
        if (employeeRepo.existsById(empId))
        {
            employeeRepo.deleteById(empId);
            return ResponseEntity.ok("Employee deleted successfully.");
        }
        else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found.");
        }
    }

    public ResponseEntity<Employee> updateEmployeeById(int empId, Employee updatedEmployeeData)
    {
        Optional<Employee> existingEmployeeOpt = employeeRepo.findById(empId);

        if (existingEmployeeOpt.isPresent())
        {
            Employee existingEmployee = existingEmployeeOpt.get();

            // Update fields
            existingEmployee.setFirstName(updatedEmployeeData.getFirstName());
            existingEmployee.setLastName(updatedEmployeeData.getLastName());
            existingEmployee.setSalary(updatedEmployeeData.getSalary());
            existingEmployee.setDepartmentId(updatedEmployeeData.getDepartmentId());
            existingEmployee.setEmail(updatedEmployeeData.getEmail());
            existingEmployee.setPhoneNumber(updatedEmployeeData.getPhoneNumber());
            existingEmployee.setUpdatedAt(LocalDate.now()); // update timestamp

            Employee updatedEmployee = employeeRepo.save(existingEmployee);
            return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<Employee> updatePartialEmployeeById(int empId, Employee updatePartialEmployee)
    {
        Optional<Employee> existingPartialEmployeeOpt = employeeRepo.findById(empId);

        if(existingPartialEmployeeOpt.isPresent())
        {
            Employee existingPartialEmployee = existingPartialEmployeeOpt.get();
            existingPartialEmployee.setFirstName(updatePartialEmployee.getFirstName());
            existingPartialEmployee.setLastName(updatePartialEmployee.getLastName());
            existingPartialEmployee.setDepartmentId(updatePartialEmployee.getDepartmentId());
            existingPartialEmployee.setUpdatedAt(LocalDate.now()); // update timestamp

            Employee updatedEmployee = employeeRepo.save(existingPartialEmployee);
            return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<List<Employee>> getEmployeesByFirstName(String firstName)
    {
        return new ResponseEntity<List<Employee>>(employeeRepo.findByFirstNameLike("%"+firstName+"%"),HttpStatus.OK);
    }
    /*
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

    public ResponseEntity<EmployeeResponse> getEmployeeWithDepartment(Integer empId)
    {
        Employee employee = employeeRepo.findById(empId).orElseThrow(() -> new RuntimeException("Employee Not Found"));

        DepartmentDTO departmentDTO = departmentFeign.getDepartmentById(employee.getDepartmentId());

        EmployeeResponse response = new EmployeeResponse(employee, departmentDTO);
        return ResponseEntity.ok(response);
    }
}
