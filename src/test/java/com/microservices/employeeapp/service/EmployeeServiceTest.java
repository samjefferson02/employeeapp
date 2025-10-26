package com.microservices.employeeapp.service;

import com.microservices.employeeapp.exception.EmployeeNotFoundException;
import com.microservices.employeeapp.model.Employee;
import com.microservices.employeeapp.repo.EmployeeRepo;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest
{
    @Mock
    EmployeeRepo employeeRepo;

    @InjectMocks
    EmployeeService employeeService;

    @BeforeAll
    public static void init()
    {
        System.out.println("Before all called");
    }

    @BeforeEach
    public void initEachTest()
    {
        System.out.println("Before each called");
    }

    @Test
    void addEmployeeShouldAddEmployeeSuccessfully()
    {
        List<Employee> employees = new ArrayList<Employee>();

        Employee employee = new Employee();
        employee.setFirstName("Sam");
        employee.setDepartmentId(2);
        employee.setEmail("samjefferson02@gmail.com");

        employees.add(employee);

        when(employeeRepo.saveAll(employees)).thenReturn(employees);

        employeeService.addNewEmployees(employees);

        assertNotNull(employees);
        assertEquals(employees.get(0).getDepartmentId(),employee.getDepartmentId());
        assertEquals(employees.get(0).getEmail(),employee.getEmail());
        assertTrue(employees.get(0).getDepartmentId()==2);
    }

    @Test
    void deleteEmployeeShouldDeleteEmployeeSuccessfully()
    {
        int empId = 1;
        when(employeeRepo.existsById(empId)).thenReturn(true);

        doNothing().when(employeeRepo).deleteById(empId);
        employeeService.deleteEmployeeById(empId);
        verify(employeeRepo,times(1)).existsById(empId);
        verify(employeeRepo,times(1)).deleteById(empId);
    }

    @Test
    void deleteEmployeeShouldThrowExceptionIfNotFound() {
        int empId = 1;

        // Mock non-existence
        when(employeeRepo.existsById(empId)).thenReturn(false);

        // Act + Assert
        EmployeeNotFoundException thrown = assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.deleteEmployeeById(empId)
        );

        assertEquals("Employee not found with id: 1", thrown.getMessage());

        // Verify delete was never called
        verify(employeeRepo, never()).deleteById(empId);
    }

    @AfterAll
    public static void destroy()
    {
        System.out.println("After all");
    }

    @AfterEach
    public void cleanup()
    {
        System.out.println("After each");
    }
}
