package com.cms.service;

import com.cms.dto.RegisterRequest;
import com.cms.entity.User;
import com.cms.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }


    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }


    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }


    public User saveUser(User user) {
        return userRepository.save(user);
    }


    /**
     * Register a new user from RegisterRequest DTO.
     * Splits fullName into firstName / lastName, encodes the password.
     */
    public User registerUser(RegisterRequest request) {

        User user = new User();

        // Support both "name" and "fullName" fields
        String fullName = request.getName() != null ? request.getName() : "";
        String[] parts = fullName.trim().split("\\s+", 2);
        user.setFirstName(parts[0]);
        user.setLastName(parts.length > 1 ? parts[1] : "");

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setActive(true);
        user.setEnabled(true);

        return userRepository.save(user);
    }


    /**
     * Update an existing user's editable fields.
     */
    public User updateUser(Long id, User updatedUser) {

        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));

        if (updatedUser.getFirstName() != null) existing.setFirstName(updatedUser.getFirstName());
        if (updatedUser.getLastName()  != null) existing.setLastName(updatedUser.getLastName());
        if (updatedUser.getPhone()     != null) existing.setPhone(updatedUser.getPhone());
        if (updatedUser.getGender()    != null) existing.setGender(updatedUser.getGender());
        if (updatedUser.getAddress()   != null) existing.setAddress(updatedUser.getAddress());

        return userRepository.save(existing);
    }


    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }


    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }


    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

}