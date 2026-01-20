package com.hotel.reservation.service.impl;

import com.hotel.reservation.model.User;
import com.hotel.reservation.repository.UserRepository;
import com.hotel.reservation.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User login(String username, String password) {

        if(username == null || username.isBlank()) {
            throw new RuntimeException("Username cannot be empty");
        }

        if(password == null || password.isBlank()) {
            throw new RuntimeException("Password cannot be empty");
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Invalid username"));

        if(!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        if(!"ACTIVE".equalsIgnoreCase(user.getStatus())) {
            throw new RuntimeException("User account is inactive");
        }

        return user;
    }
}
