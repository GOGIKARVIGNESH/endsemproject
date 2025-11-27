package com.example.portfolio.controller;

import com.example.portfolio.entity.Project;
import com.example.portfolio.repo.ProjectRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {
  private final ProjectRepository repo;
  public ProjectController(ProjectRepository repo){this.repo=repo;}

  @GetMapping
  public List<Project> all(){ return repo.findAll(); }

  @GetMapping("{id}")
  public ResponseEntity<Project> get(@PathVariable Long id){
    return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  // simple admin token header check (header: X-ADMIN-TOKEN)
  private boolean isAdmin(String token, String real){ return token != null && token.equals(real); }

  @PostMapping
  public ResponseEntity<Project> create(@RequestHeader(value="X-ADMIN-TOKEN", required=false) String token,
                                        @RequestBody Project p,
                                        @org.springframework.beans.factory.annotation.Value("${app.admin-token}") String adminToken){
    if(!isAdmin(token, adminToken)) return ResponseEntity.status(401).build();
    p.setCreatedAt(LocalDate.now());
    return ResponseEntity.ok(repo.save(p));
  }

  @PutMapping("{id}")
  public ResponseEntity<Project> update(@RequestHeader(value="X-ADMIN-TOKEN", required=false) String token,
                                        @PathVariable Long id,
                                        @RequestBody Project p,
                                        @org.springframework.beans.factory.annotation.Value("${app.admin-token}") String adminToken){
    if(!isAdmin(token, adminToken)) return ResponseEntity.status(401).build();
    return repo.findById(id).map(existing -> {
      existing.setTitle(p.getTitle());
      existing.setDescription(p.getDescription());
      existing.setTechStack(p.getTechStack());
      existing.setImageUrl(p.getImageUrl());
      existing.setProjectUrl(p.getProjectUrl());
      repo.save(existing);
      return ResponseEntity.ok(existing);
    }).orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("{id}")
  public ResponseEntity<Void> delete(@RequestHeader(value="X-ADMIN-TOKEN", required=false) String token,
                                     @PathVariable Long id,
                                     @org.springframework.beans.factory.annotation.Value("${app.admin-token}") String adminToken){
    if(!isAdmin(token, adminToken)) return ResponseEntity.status(401).build();
    repo.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
