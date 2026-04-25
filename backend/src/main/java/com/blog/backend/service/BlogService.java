package com.blog.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blog.backend.model.Blog;
import com.blog.backend.repository.BlogRepository;

@Service
public class BlogService {

    @Autowired
    private BlogRepository repo;

    public List<Blog> getAllBlogs() {
        return repo.findAll();
    }

    public Blog saveBlog(Blog blog) {
        return repo.save(blog);
    }

    public Blog updateBlog(Long id, Blog blog) {
        Blog existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setTitle(blog.getTitle());
            existing.setContent(blog.getContent());
            existing.setAuthor(blog.getAuthor());
            return repo.save(existing);
        }
        return null;
    }

    public void deleteBlog(Long id) {
        repo.deleteById(id);
    }
}