package com.examly.springapp.controller;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    private final UserRoleMappingService service;

    public UserRoleMappingController(UserRoleMappingService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserRoleMapping> add(@RequestBody UserRoleMapping mapping) {
        return ResponseEntity.status(201).body(service.create(mapping));
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getById(@PathVariable Long id) {
        UserRoleMapping m = service.getById(id);
        return m == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(m);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> update(@PathVariable Long id, @RequestBody UserRoleMapping mapping) {
        UserRoleMapping updated = service.update(id, mapping);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> list = service.getByUserId(userId);
        if (list == null || list.isEmpty()) return ResponseEntity.noContent().build(); // 204
        return ResponseEntity.ok(list);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getByUserIdAndRoleId(
            @PathVariable Long userId,
            @PathVariable Long roleId) {
        UserRoleMapping m = service.getByUserIdAndRoleId(userId, roleId);
        return m == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(m);
    }
}
