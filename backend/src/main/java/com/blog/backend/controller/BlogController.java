package com.blog.backend.controller;

import com.blog.backend.model.Blog;
import com.blog.backend.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    @Autowired
    private BlogService service;

    @GetMapping
    public List<Blog> getAll() {
        return service.getAllBlogs();
    }

    @PostMapping
    public Blog create(@RequestBody Blog blog) {
        return service.saveBlog(blog);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteBlog(id);
    }
}