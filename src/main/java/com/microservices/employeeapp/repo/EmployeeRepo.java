package com.microservices.employeeapp.repo;

import com.microservices.employeeapp.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Integer>
{
    public List<Employee> findByFirstNameLike(String firstName);

//    public List<Employee> findName(String firstName);
}
