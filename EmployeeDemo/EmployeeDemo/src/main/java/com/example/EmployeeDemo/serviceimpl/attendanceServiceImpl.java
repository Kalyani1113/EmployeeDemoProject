package com.example.EmployeeDemo.serviceimpl;

import com.example.EmployeeDemo.Entity.Attendance;
import com.example.EmployeeDemo.Repository.AttendanceRepository;
import com.example.EmployeeDemo.Service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class attendanceServiceImpl implements AttendanceService {

    @Autowired
    AttendanceRepository kalyani;
    @Override
    public Attendance SaveAttendance(Attendance attendance){
        return kalyani.save(attendance);
    }

}
