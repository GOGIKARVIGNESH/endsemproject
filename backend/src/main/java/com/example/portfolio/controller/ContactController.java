package com.example.portfolio.controller;

import com.example.portfolio.dto.ContactRequest;
import com.example.portfolio.entity.ContactMessage;
import com.example.portfolio.repo.ContactRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {
  private final ContactRepository repo;
  public ContactController(ContactRepository repo){this.repo=repo;}

  @PostMapping
  public ResponseEntity<?> contact(@Valid @RequestBody ContactRequest req){
    ContactMessage m = ContactMessage.builder()
      .name(req.getName())
      .email(req.getEmail())
      .message(req.getMessage())
      .receivedAt(LocalDateTime.now())
      .build();
    repo.save(m);
    // In production: send email via SMTP or external service
    return ResponseEntity.ok().build();
  }
}
