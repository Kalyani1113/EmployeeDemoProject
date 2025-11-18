package com.example.EmployeeDemo.Repository;

import com.example.EmployeeDemo.Entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<Attendance,Long> {

}
