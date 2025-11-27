package com.example.portfolio.repo;

import com.example.portfolio.entity.BlogPost;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BlogRepository extends JpaRepository<BlogPost, Long> {}
