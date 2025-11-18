package com.example.EmployeeDemo.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
public class Restaurent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderid;
    private String customername;
    private String foodname;

    @OneToMany(mappedBy = "restaurent",cascade = CascadeType.ALL)
    private List<Employee> employees=new ArrayList<>();
}
