package com.hotel.reservation.controller;

import com.hotel.reservation.dto.LoginRequestDTO;
import com.hotel.reservation.dto.SessionUserDTO;
import com.hotel.reservation.model.User;
import com.hotel.reservation.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public SessionUserDTO login(@Valid @RequestBody LoginRequestDTO dto, HttpSession session) {

        User user = authService.login(dto.getUsername(), dto.getPassword());

        // store session
        session.setAttribute("USER_ID", user.getUserId());
        session.setAttribute("ROLE", user.getRole() != null ? user.getRole().getRoleName() : null);
        session.setAttribute("USERNAME", user.getUsername());
        session.setAttribute("FULL_NAME", user.getFullName());

        return new SessionUserDTO(
                user.getUserId(),
                user.getUsername(),
                user.getFullName(),
                user.getRole() != null ? user.getRole().getRoleName() : null
        );
    }

    @GetMapping("/me")
    public SessionUserDTO me(HttpSession session) {
        Integer id = (Integer) session.getAttribute("USER_ID");
        if (id == null) return null;

        return new SessionUserDTO(
                id,
                (String) session.getAttribute("USERNAME"),
                (String) session.getAttribute("FULL_NAME"),
                (String) session.getAttribute("ROLE")
        );
    }

    @PostMapping("/logout")
    public void logout(HttpSession session) {
        session.invalidate();
    }
}
