package com.example.portfolio.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;

@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ContactMessage {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String email;
  @Column(length = 2000)
  private String message;
  private LocalDateTime receivedAt;
}
