package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    private final UserRoleMappingRepo repo;

    public UserRoleMappingServiceImpl(UserRoleMappingRepo repo) {
        this.repo = repo;
    }

    public UserRoleMapping create(UserRoleMapping mapping) { return repo.save(mapping); }
    public List<UserRoleMapping> getAll() { return repo.findAll(); }
    public UserRoleMapping getById(Long id) { return repo.findById(id).orElse(null); }

    
    @Override
public UserRoleMapping update(Long id, UserRoleMapping mapping) {
    return repo.findById(id).map(existing -> {
        existing.setUser(mapping.getUser());
        existing.setRole(mapping.getRole());
        return repo.save(existing);
    }).orElse(null);
}


    public List<UserRoleMapping> getByUserId(Long userId) {
        return repo.findByUser_UserId(userId);
    }

    public UserRoleMapping getByUserIdAndRoleId(Long userId, Long roleId) {
        return repo.findByUser_UserIdAndRole_RoleId(userId, roleId).orElse(null);
    }
}
