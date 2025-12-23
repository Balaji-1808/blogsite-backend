package com.blog_app.demo.service;

import com.blog_app.demo.model.User;
import com.blog_app.demo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    public String addUser(User user){
        userRepo.save(user);
        return "User added successfully";
    }

}
