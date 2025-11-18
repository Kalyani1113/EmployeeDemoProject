package com.example.EmployeeDemo.serviceimpl;

import com.example.EmployeeDemo.CustomException.UserNotFoundException;
import com.example.EmployeeDemo.Entity.User;
import com.example.EmployeeDemo.Repository.userRepository;
import com.example.EmployeeDemo.Service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class userServiceImpl implements UserService {

    private static final Logger log= LoggerFactory.getLogger(userServiceImpl.class);
    @Autowired
    userRepository ur;

    @Override
    public User saveUser(User user){
        try{
        log.info("Entering in saveUser method with name "+user.getName());
        if (user.getName()==null){
            throw new RuntimeException("Name may not be null");
        }
        return ur.save(user);
    }
    catch (Exception e){
          log.warn(e.getMessage());
          throw new RuntimeException(e.getMessage());
    }
    }

    @Override
    public User GetByUserId(Long id) {
        try{
        return ur.findById(id).orElseThrow(()-> new RuntimeException("User id not found"));
    }
    catch (UserNotFoundException e){
            throw new UserNotFoundException("User id not found");
    }
        catch (Exception e){
            throw new RuntimeException("Error while getting the user");
        }
    }

    @Override
    public List<User> GetAllUser() {
        return ur.findAll();
    }


@Override
    public String deleteUser(Long id) {
        try {
            ur.deleteById(id);
            return "User deleated successfully";
        }
        catch (Exception e){
            throw new UserNotFoundException("Id not found");
        }
    }


    @Override
    public User updateUser(Long id,User user){
        try{
            User existingUser=ur.findById(id).orElseThrow(()->new RuntimeException("Id not found"));
            existingUser.setName((user.getName()));
            existingUser.setAddress((user.getAddress()));

            return ur.save(existingUser);
        }
        catch (Exception e){
            throw new UserNotFoundException("User not found");
        }
    }
}
