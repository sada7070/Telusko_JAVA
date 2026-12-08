package com.example.spring_secc_demo.controller;

import com.example.spring_secc_demo.model.User;
import com.example.spring_secc_demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService service;

    // to add new data to DB
    @PostMapping("register")
    public User register(@RequestBody User user) {
        return service.saveUser(user);
    }
}
