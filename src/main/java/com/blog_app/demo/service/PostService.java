package com.blog_app.demo.service;

import com.blog_app.demo.model.Post;
import com.blog_app.demo.repo.PostRepo;
import org.springframework.beans.factory.annotation.Autowired;

public class PostService {

    @Autowired
    PostRepo postRepo;

    public String createPost(Post post){
        postRepo.save(post);
        return "Post added successfully";
    }
}
