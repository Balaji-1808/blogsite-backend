package com.blog_app.demo.controller;

import com.blog_app.demo.model.User;
import com.blog_app.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("add")
    public String addUser(@RequestBody User user){
        return userService.addUser(user);
    }

}
