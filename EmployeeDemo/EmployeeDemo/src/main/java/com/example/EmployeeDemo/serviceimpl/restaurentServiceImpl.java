package com.example.EmployeeDemo.serviceimpl;

import com.example.EmployeeDemo.Entity.Restaurent;
import com.example.EmployeeDemo.Repository.RestaurentRepository;
import com.example.EmployeeDemo.Service.RestaurentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class restaurentServiceImpl implements RestaurentService {

    @Autowired
    RestaurentRepository res;

    @Override
    public Restaurent saveRestaurent(Restaurent restaurent){
        return res.save(restaurent);
    }

    @Override
    public Restaurent getByOrderId(Long id){
        return res.findById(id).orElseThrow(()-> new RuntimeException("Order id not found"));
    }


    public List<Restaurent> GetAllOrder(){
        return res.findAll();
    }


    public String deleteRestaurent(Long id){
res.deleteById(id);
return "Restaurent successfully deleated";
    }
}
