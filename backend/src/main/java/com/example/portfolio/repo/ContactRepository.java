package com.example.portfolio.repo;

import com.example.portfolio.entity.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ContactRepository extends JpaRepository<ContactMessage, Long> {}
