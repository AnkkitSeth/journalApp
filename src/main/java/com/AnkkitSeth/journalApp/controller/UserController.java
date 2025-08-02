package com.AnkkitSeth.journalApp.controller;

import com.AnkkitSeth.journalApp.entity.User;
import com.AnkkitSeth.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/user")
    public String createUser(@RequestBody User user) {
        userService.saveEntry(user);
        return "User created successfully";
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAll();
    }
}
