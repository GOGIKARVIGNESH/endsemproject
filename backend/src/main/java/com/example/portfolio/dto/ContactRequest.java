package com.example.portfolio.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactRequest {
  @NotBlank private String name;
  @NotBlank @Email private String email;
  @NotBlank private String message;
}
