package com.example.EmployeeDemo.Controller;

import com.example.EmployeeDemo.Entity.Restaurent;
import com.example.EmployeeDemo.Service.RestaurentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest")
public class RestaurentController {
    @Autowired
    RestaurentService rest;

    @PostMapping("/save")
    public ResponseEntity <Restaurent> saveFood(@RequestBody Restaurent res){
        Restaurent r=rest.saveRestaurent(res);
        return ResponseEntity.ok(r);
    }

    @GetMapping("/{id}")
    public ResponseEntity <Restaurent> FindById(@PathVariable Long id){
        Restaurent res = rest.getByOrderId(id);

        return ResponseEntity.ok(res);
    }

    @GetMapping("/GetAllRestaurent")
    public List<Restaurent>getAllRestaurent(){
        return rest.GetAllOrder();
    }

    @DeleteMapping("/{id}")
   public ResponseEntity<String> deleteRestaurent(@PathVariable Long id){
       String str=rest.deleteRestaurent(id);

        return ResponseEntity.ok(str);
    }
}
