package com.example.gradetracker.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gradetracker.model.User;
import com.example.gradetracker.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }
    public Optional<User> findByUsername(String username){ return repo.findByUsername(username); }
    public User save(User u){ return repo.save(u); }
}
