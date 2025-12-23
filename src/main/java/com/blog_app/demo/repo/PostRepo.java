package com.blog_app.demo.repo;

import com.blog_app.demo.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Pageable;

public interface PostRepo extends JpaRepository<Post, Long> {
    Page<Post> findAll(Pageable pageable);
}


