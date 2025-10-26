package com.microservices.employeeapp.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Employee
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int employeeId;          // int for the unique employee identifier
    private String firstName;        // String for the employee's first name
    private String lastName;         // String for the employee's last name
    private String email;            // String for the employee's email
    private String phoneNumber;      // String for the employee's phone number
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireDate;           // Date for the employee's hire date
    private double salary;           // double for the employee's salary (using decimal precision)
    private int departmentId;        // int for the department ID the employee belongs to
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate createdAt;          // Date for the creation timestamp
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate updatedAt;          // Date for the last update timestamp
}
