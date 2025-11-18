package com.example.EmployeeDemo.Service;

import com.example.EmployeeDemo.Entity.User;

import java.util.List;

public interface UserService {

    public User saveUser(User user);

    public User GetByUserId(Long id);

    public List<User> GetAllUser();

    public String deleteUser(Long id);

    public User updateUser(Long id,User user);
}
