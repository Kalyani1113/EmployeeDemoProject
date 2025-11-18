package com.example.EmployeeDemo.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String address;

//    @OneToOne
//    @JoinColumn(name="attendance_Id")
//    private Attendance attendance;

    @ManyToOne
    @JoinColumn(name ="orderid")
    private Restaurent restaurent;

}
