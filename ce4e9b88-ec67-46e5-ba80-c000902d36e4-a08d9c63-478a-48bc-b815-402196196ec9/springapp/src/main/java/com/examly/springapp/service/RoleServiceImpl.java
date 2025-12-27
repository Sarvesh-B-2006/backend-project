package com.examly.springapp.service;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepo roleRepo;

    public RoleServiceImpl(RoleRepo roleRepo) {
        this.roleRepo = roleRepo;
    }

    public Role create(Role role) { return roleRepo.save(role); }
    public List<Role> getAll() { return roleRepo.findAll(); }
    public Role getById(Long id) { return roleRepo.findById(id).orElse(null); }

    public Role update(Long id, Role role) {
        return roleRepo.findById(id).map(existing -> {
            existing.setRoleName(role.getRoleName());
            return roleRepo.save(existing);
        }).orElse(null);
    }

    public boolean delete(Long id) {
        if (!roleRepo.existsById(id)) return false;
        roleRepo.deleteById(id);
        return true;
    }

    public Page<Role> getAllPaged(Pageable pageable) {
        return roleRepo.findAll(pageable);
    }
}
