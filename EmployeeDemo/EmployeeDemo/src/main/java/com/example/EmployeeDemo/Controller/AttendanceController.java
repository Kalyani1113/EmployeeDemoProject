package com.example.EmployeeDemo.Controller;

import com.example.EmployeeDemo.Entity.Attendance;
import com.example.EmployeeDemo.Service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Attendance")
public class AttendanceController {

    @Autowired
    AttendanceService attendenceS;
    @PostMapping
    public Attendance Attendance(@RequestBody Attendance attendance){
        return attendenceS.SaveAttendance(attendance);
    }
}
