package com.blog.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.backend.model.Blog;

public interface BlogRepository extends JpaRepository<Blog, Long> {
}