package com.example.Blog.controller;

import com.example.Blog.entity.BlogPost;
import com.example.Blog.service.BlogService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @PostMapping
    public ResponseEntity<BlogPost> createBlog(@RequestBody BlogPost blogPost, Authentication authentication){
        String username = authentication.getName();
        BlogPost createdPost = blogService.create(blogPost, username);
        return ResponseEntity.status(201).body(createdPost);
    }

    @GetMapping
    public List<BlogPost> getAllBlogs() {
        return blogService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlogPost> getBlogById(@PathVariable Long id) {
        return blogService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<BlogPost> searchBlogs(@RequestParam String keyword) {
        return blogService.search(keyword);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBlog(@PathVariable Long id) {
        blogService.delete(id);
        return ResponseEntity.noContent().build();
    }
}