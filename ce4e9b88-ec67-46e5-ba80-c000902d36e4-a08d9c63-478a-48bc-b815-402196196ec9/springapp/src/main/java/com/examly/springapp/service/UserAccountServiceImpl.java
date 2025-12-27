package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    private final UserAccountRepo repo;

    public UserAccountServiceImpl(UserAccountRepo repo) {
        this.repo = repo;
    }

    public UserAccount create(UserAccount user) { return repo.save(user); }
    public List<UserAccount> getAll() { return repo.findAll(); }
    public UserAccount getById(Long id) { return repo.findById(id).orElse(null); }
}
