package com.example.EmployeeDemo.serviceimpl;

import com.example.EmployeeDemo.CustomException.EmployeeNotFoundException;
import com.example.EmployeeDemo.Entity.Employee;
import com.example.EmployeeDemo.Repository.employeeRepository;
import com.example.EmployeeDemo.Service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class employeeServiceImpl implements EmployeeService {

    private static final Logger log= LoggerFactory.getLogger(employeeServiceImpl.class);
@Autowired
    employeeRepository employeeRepository;


    public Employee saveEmployee(Employee employee){

        try{
            log.info("Entering in save employee method with name"+employee.getName());
            if (employee.getName()==null){
                throw new RuntimeException("Name may not be null");
            }
            return employeeRepository.save(employee);
        }
        catch (Exception e){
            log.warn(e.getMessage());
            throw new RuntimeException(e.getMessage());
        }

    }

    @Override
    public Employee getById(Long id){

        try {

            return employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Id not found"));
        }
        catch (EmployeeNotFoundException e){
            throw new EmployeeNotFoundException("Employee ID not found");
        }
        catch (Exception e){
            throw new  RuntimeException("Error while getting the employee");
        }

    }


@Override
    public String deleteEmployee(Long id){

    try {
        employeeRepository.deleteById(id);

            return "Employee successfully deleated";
        }
    catch (Exception e){
        throw new EmployeeNotFoundException("ID not found");
    }
    }


    @Override
    public Employee updateEmployee(Long id,Employee employee){
        try {
            Employee existingEmployee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Id not found"));
            existingEmployee.setName((employee.getName()));
            existingEmployee.setAddress(employee.getAddress());

            return employeeRepository.save(existingEmployee);
        }
        catch (Exception e){
            throw new EmployeeNotFoundException("Employee not found");
        }
    }
}
