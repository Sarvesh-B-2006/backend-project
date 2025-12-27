package com.examly.springapp.service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepo profileRepo;

    public ProfileServiceImpl(ProfileRepo profileRepo) {
        this.profileRepo = profileRepo;
    }

    public Profile create(Profile profile) { return profileRepo.save(profile); }
    public List<Profile> getAll() { return profileRepo.findAll(); }
    public Profile getById(Long id) { return profileRepo.findById(id).orElse(null); }

    public Profile update(Long id, Profile profile) {
        return profileRepo.findById(id).map(existing -> {
            existing.setFirstName(profile.getFirstName());
            existing.setLastName(profile.getLastName());
            existing.setAddress(profile.getAddress());
            existing.setDob(profile.getDob());
            return profileRepo.save(existing);
        }).orElse(null);
    }

    public List<Profile> getByFirstName(String firstName) {
        return profileRepo.findByFirstName(firstName);
    }

    public List<Profile> getByFirstNameAndAddress(String firstName, String address) {
        return profileRepo.findByFirstNameAndAddress(firstName, address);
    }
}
