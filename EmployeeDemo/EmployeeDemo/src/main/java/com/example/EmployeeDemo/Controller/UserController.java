package com.example.EmployeeDemo.Controller;

import com.example.EmployeeDemo.Entity.Restaurent;
import com.example.EmployeeDemo.Entity.User;
import com.example.EmployeeDemo.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/requestM")
public class UserController {

    @Autowired
    UserService users;

    @PostMapping("/save")
   public ResponseEntity<?> saveUse(@RequestBody User user){
        try {
            User u = users.saveUser(user);
            return ResponseEntity.ok(u);
        }
    catch (Exception e){
            return ResponseEntity.status(HttpStatus.CREATED).body(e.getMessage());
    }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> FindById(@PathVariable Long id){
        try {
            User ur = users.GetByUserId(id);
            return ResponseEntity.ok(ur);
        }
        catch (Exception e){
            return ResponseEntity.internalServerError().body(e);
        }
    }

    @GetMapping("/GetAllUsers")
    public List<?> getAllUser(){
        try{
            User urr=users.GetAllUser();
        return ResponseEntity.accepted().body(urr);
    }
    catch (Exception e){
            return ResponseEntity.internalServerError().body(e);
    }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deleteUser(@PathVariable Long id){
        try {
            String s = users.deleteUser(id);
            return ResponseEntity.ok(s);
        }
        catch (Exception e){
            return ResponseEntity.ok(e);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUsr(@PathVariable Long id,@RequestBody User user){
        try{
            User u=users.updateUser(id, user);
            return ResponseEntity.ok(u);
        }
        catch (Exception e){
            return ResponseEntity.badRequest().body(e);
        }
    }
}
