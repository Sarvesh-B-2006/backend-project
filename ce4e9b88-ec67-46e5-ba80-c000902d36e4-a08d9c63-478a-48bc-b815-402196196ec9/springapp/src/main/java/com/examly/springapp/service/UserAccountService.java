package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;

import java.util.List;

public interface UserAccountService {
    UserAccount create(UserAccount user);
    List<UserAccount> getAll();
    UserAccount getById(Long id);
}
