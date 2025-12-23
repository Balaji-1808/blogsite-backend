package com.blog_app.demo.controller;

import com.blog_app.demo.model.Post;
import com.blog_app.demo.repo.PostRepo;
import com.blog_app.demo.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    @Autowired
    private PostRepo postRepository;
    PostService postService;

    @PostMapping("addPost")
    public String createPost(@RequestBody Post post) {
        postRepository.save(post);
        return "Post created";
    }

    @GetMapping("allPosts")
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    @GetMapping("/{id}")
    public Post getPost(@PathVariable Long id) {
        return postRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Post updatePost(@PathVariable Long id, @RequestBody Post newPost) {
        Post post = postRepository.findById(id).orElse(null);

        if (post == null) return null;

        post.setTitle(newPost.getTitle());
        post.setContent(newPost.getContent());
//        post.setAuthorId(newPost.getAuthorId());

        return postRepository.save(post);
    }

    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable Long id) {
        postRepository.deleteById(id);
        return "Post deleted";
    }
}
