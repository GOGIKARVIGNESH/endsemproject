package com.example.portfolio.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.*;

@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class BlogPost {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String title;
  @Column(length = 5000)
  private String content;
  private String author;
  private LocalDate publishedAt;
}
