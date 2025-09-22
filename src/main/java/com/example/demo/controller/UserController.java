package com.example.demo.controller;

import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;
    @GetMapping
    public List<User> getUsers()
    {
        return userService.allUser();
    }
    @PostMapping
    public void addUser(@RequestBody User user)
    {
        userService.saveUser(user);
    }
}
