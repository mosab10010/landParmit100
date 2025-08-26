package com.landpermit.landpermit.service;

import com.landpermit.landpermit.domain.Role;
import com.landpermit.landpermit.domain.User;
import com.landpermit.landpermit.repositories.RoleRepository;
import com.landpermit.landpermit.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private RoleRepository roleRepo;

    public User register(User user) {
        // Check if username already exists
        if (userRepo.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        // Set default role as USER if no roles specified
        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            Set<Role> defaultRoles = new HashSet<>();
            Role userRole = roleRepo.findByName("USER").orElseGet(() -> {
                Role newRole = new Role("USER");
                return roleRepo.save(newRole);
            });
            defaultRoles.add(userRole);
            user.setRoles(defaultRoles);
        }

        // Set password as plain text since we removed security
        user.setPassword(user.getPassword());
        user.setEnabled(true);

        return userRepo.save(user);
    }

    public User findByUsername(String username) {
        return userRepo.findByUsername(username).orElse(null);
    }
}