package com.example.EmployeeDemo.Service;

import com.example.EmployeeDemo.Entity.Employee;

public interface EmployeeService {

    public Employee saveEmployee(Employee employee);

    public Employee getById(Long id);

    public String deleteEmployee(Long id);

    public Employee updateEmployee(Long id,Employee employee);

    //public Employee getAllEmployee();
}
