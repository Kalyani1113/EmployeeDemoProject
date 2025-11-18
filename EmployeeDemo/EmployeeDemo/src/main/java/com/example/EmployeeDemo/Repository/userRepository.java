package com.example.EmployeeDemo.Repository;

import com.example.EmployeeDemo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepository extends JpaRepository<User , Long> {
}
