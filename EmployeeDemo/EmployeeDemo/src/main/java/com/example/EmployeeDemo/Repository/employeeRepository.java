package com.example.EmployeeDemo.Repository;

import com.example.EmployeeDemo.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface employeeRepository extends JpaRepository<Employee,Long> {

}
