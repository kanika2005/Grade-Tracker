package com.example.gradetracker.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.gradetracker.model.User;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUsername(String username);
    java.util.List<User> findByRole(String role);

}
