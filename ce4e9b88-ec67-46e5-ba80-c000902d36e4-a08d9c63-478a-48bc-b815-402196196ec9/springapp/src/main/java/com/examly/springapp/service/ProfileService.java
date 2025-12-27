package com.examly.springapp.service;

import com.examly.springapp.model.Profile;

import java.util.List;

public interface ProfileService {
    Profile create(Profile profile);
    List<Profile> getAll();
    Profile getById(Long id);
    Profile update(Long id, Profile profile);

    List<Profile> getByFirstName(String firstName);
    List<Profile> getByFirstNameAndAddress(String firstName, String address);
}
