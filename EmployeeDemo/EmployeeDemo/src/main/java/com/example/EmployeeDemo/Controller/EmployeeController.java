package com.example.EmployeeDemo.Controller;

import com.example.EmployeeDemo.Entity.Employee;
import com.example.EmployeeDemo.Service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/employee")

public class EmployeeController {

    private static final Logger abc= LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    EmployeeService empservice;

    @PostMapping("/save")
    public ResponseEntity<?> SaveEmployee(@RequestBody Employee emp ) {
 //   public ResponseEntity<?> SaveEmployee(@RequestParam String name,@RequestParam String address ) {
        try {
//            Employee a=new Employee();
//            a.setName(name);
//            a.setAddress(address);
            Employee e = empservice.saveEmployee(emp);

            return ResponseEntity.status(HttpStatus.CREATED).body(e);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

        }


    @GetMapping("/{id}")
    public ResponseEntity <?> getEmployeeById(@PathVariable Long id){

        try {
            Employee em = empservice.getById(id);

            return ResponseEntity.accepted().body(em);
        }
        catch (Exception e){
            return ResponseEntity.internalServerError().body(e);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deleteEmployee(@PathVariable Long id){

        try {
            String str = empservice.deleteEmployee(id);

            return ResponseEntity.ok(str);
        }catch (Exception e){
            return ResponseEntity.ok(e);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id,@RequestBody Employee employee) {

        try {
            Employee em = empservice.updateEmployee(id, employee);
            return ResponseEntity.ok(em);
        }
        catch (Exception e) {
           return ResponseEntity.badRequest().body(e);
        }
    }
}
