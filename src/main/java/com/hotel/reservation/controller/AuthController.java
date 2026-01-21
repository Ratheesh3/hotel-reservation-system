package com.hotel.reservation.controller;

import com.hotel.reservation.dto.LoginRequestDTO;
import com.hotel.reservation.model.User;
import com.hotel.reservation.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public User login(@RequestBody LoginRequestDTO dto) {
        return authService.login(dto.getUsername(), dto.getPassword());
    }
}
