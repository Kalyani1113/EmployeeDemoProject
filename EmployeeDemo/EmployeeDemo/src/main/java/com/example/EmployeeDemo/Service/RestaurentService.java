package com.example.EmployeeDemo.Service;

import com.example.EmployeeDemo.Entity.Restaurent;

import java.util.List;


public interface RestaurentService {

    public Restaurent saveRestaurent(Restaurent restaurent);

    public Restaurent getByOrderId(Long id);

    public List<Restaurent> GetAllOrder();

    public String deleteRestaurent(Long id);
}
