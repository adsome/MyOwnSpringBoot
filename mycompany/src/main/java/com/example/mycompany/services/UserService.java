package com.example.mycompany.services;

import com.example.mycompany.model.User;
import com.example.mycompany.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    // Dependency Injection (Composition)
    private final UserRepository userRepository;

    @Autowired // Injection via constructor is preferred
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // --- READ Operations ---
    @Transactional(readOnly = true) // Optimization for read-only tasks
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<User> findUserById(Long id) {
        return userRepository.findById(id);
    }



    // --- CREATE/UPDATE Operation (with Business Logic) ---
    @Transactional // Transaction starts here and commits upon successful return
    public User saveUser(User user) {
        // Business Rule: Check if username already exists
        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new RuntimeException("Username already taken: " + user.getUsername());
        }

        // Delegate the actual persistence to the Repository
        return userRepository.save(user);
    }

    // --- DELETE Operation ---
    @Transactional
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}