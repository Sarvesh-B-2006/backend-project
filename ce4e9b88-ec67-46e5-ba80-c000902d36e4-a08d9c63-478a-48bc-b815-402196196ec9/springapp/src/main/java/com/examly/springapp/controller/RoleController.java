package com.examly.springapp.controller;

import com.examly.springapp.model.Role;
import com.examly.springapp.service.RoleService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }
    @PostMapping
public ResponseEntity<Role> addRole(@RequestBody Role role) {
    if (role == null) {
        return ResponseEntity.badRequest().build(); // 400
    }
    return ResponseEntity.status(201).body(roleService.create(role));
}


    
    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Role> getRoleById(@PathVariable Long id) {
        Role r = roleService.getById(id);
        return r == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(r);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Role> updateRole(@PathVariable Long id, @RequestBody Role role) {
        Role updated = roleService.update(id, role);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRole(@PathVariable Long id) {
        boolean ok = roleService.delete(id);
        return ok ? ResponseEntity.ok("Deleted") : ResponseEntity.notFound().build();
    }

    // ✅ Day9 expects /api/roles/page/{pageNumber}/{pageSize}
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Role>> getRolesByPage(
            @PathVariable int pageNumber,
            @PathVariable int pageSize,
            @RequestParam(defaultValue = "roleId") String sortBy) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy));
        return ResponseEntity.ok(roleService.getAllPaged(pageable));
    }
}
