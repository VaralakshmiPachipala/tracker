package com.example.tracker.service;

import com.example.tracker.model.UserModel;
import com.example.tracker.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepo userRepo;

    public  UserService(UserRepo repo) {
        this.userRepo = repo;
    }
    public UserModel createUser(UserModel user) {
        return this.userRepo.save(user);
    }
    public UserModel getUser(Long id) {
        return this.userRepo.getReferenceById(id);
    }
    public List<UserModel> getAllUsers() {
        return this.userRepo.findAll();
    }
}
