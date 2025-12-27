package com.examly.springapp.service;

import com.examly.springapp.model.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RoleService {
    Role create(Role role);
    List<Role> getAll();
    Role getById(Long id);
    Role update(Long id, Role role);
    boolean delete(Long id);
    Page<Role> getAllPaged(Pageable pageable);
}
