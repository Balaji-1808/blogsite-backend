package com.blog_app.demo.controller;

import com.blog_app.demo.model.Comment;
import com.blog_app.demo.repo.CommentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/comments")
public class CommentController {

    @Autowired
    private CommentRepo commentRepo;

    // CREATE COMMENT
    @PostMapping("add")
    public String addComment(@RequestBody Comment comment) {
        commentRepo.save(comment);
        return "Comment posted successfully";
    }

    // UPDATE COMMENT (by comment ID)
    @PutMapping("/{id}")
    public Comment updateComment(@PathVariable Long id,
                                 @RequestBody Comment newComment) {

        Comment existingComment = commentRepo.findById(id).orElse(null);

        if (existingComment == null) {
            return null; // later replace with exception
        }

        existingComment.setContent(newComment.getContent());

        return commentRepo.save(existingComment);
    }

    @GetMapping("/{id}")
    public Optional<Comment> getCommentsByPost(@RequestParam("post_id") Long postId) {
        return commentRepo.findById(postId);
    }


}
