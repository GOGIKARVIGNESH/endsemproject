package com.example.portfolio.controller;

import com.example.portfolio.entity.BlogPost;
import com.example.portfolio.repo.BlogRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/blogs")
@CrossOrigin(origins = "*")
public class BlogController {
  private final BlogRepository repo;
  public BlogController(BlogRepository repo){this.repo=repo;}

  @GetMapping
  public List<BlogPost> all(){ return repo.findAll(); }

  @GetMapping("{id}")
  public ResponseEntity<BlogPost> get(@PathVariable Long id){
    return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<BlogPost> create(@RequestHeader(value="X-ADMIN-TOKEN", required=false) String token,
                                         @RequestBody BlogPost b,
                                         @org.springframework.beans.factory.annotation.Value("${app.admin-token}") String adminToken){
    if(token == null || !token.equals(adminToken)) return ResponseEntity.status(401).build();
    b.setPublishedAt(LocalDate.now());
    return ResponseEntity.ok(repo.save(b));
  }

  @DeleteMapping("{id}")
  public ResponseEntity<Void> delete(@RequestHeader(value="X-ADMIN-TOKEN", required=false) String token,
                                     @PathVariable Long id,
                                     @org.springframework.beans.factory.annotation.Value("${app.admin-token}") String adminToken){
    if(token == null || !token.equals(adminToken)) return ResponseEntity.status(401).build();
    repo.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
