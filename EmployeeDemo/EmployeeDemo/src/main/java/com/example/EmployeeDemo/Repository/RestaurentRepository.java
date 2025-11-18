package com.example.EmployeeDemo.Repository;

import com.example.EmployeeDemo.Entity.Restaurent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurentRepository extends JpaRepository<Restaurent,Long> {

}
