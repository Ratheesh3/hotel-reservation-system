package com.hotel.reservation.controller;

import com.hotel.reservation.dto.LoginRequestDTO;
import com.hotel.reservation.dto.LoginResponseDTO;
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
    public LoginResponseDTO login(@RequestBody LoginRequestDTO dto) {
        User user = authService.login(dto.getUsername(), dto.getPassword());

        String roleName = (user.getRole() != null) ? user.getRole().getRoleName() : null;

        return new LoginResponseDTO(
                user.getUserId(),
                user.getUsername(),
                user.getFullName(),
                roleName
        );
    }
}
