package com.example.portfolio.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.*;

@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Project {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String title;
  @Column(length = 2000)
  private String description;
  private String techStack;
  private String imageUrl;
  private String projectUrl;
  private LocalDate createdAt;
}
