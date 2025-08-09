package com.piyush.Ecomm.controller;

import com.piyush.Ecomm.model.User;
import com.piyush.Ecomm.servive.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class Usercontroller {
    @Autowired
    private UserService userservice;
    @PostMapping("/register")
    public User requestuser (@RequestBody User user){
        return userservice.registeruser(user);
    }
    @PostMapping("/login")
   public User login(User user){
        return userservice.loginuser(user.getEmail(),user.getPassword());
   }
   @GetMapping("/getuser")
   public List<User> getAllUser(){
        return userservice.getAllUser();
   }
}
