package com.hotel.reservation.service;

import com.hotel.reservation.model.User;
import com.hotel.reservation.service.AuthService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
public class AuthServiceTest {

    @Autowired
    private AuthService authService;

    @Test
    void testValidLogin() {
        User user = authService.login("system_admin", "admin@123");
        assertNotNull(user);
    }
}
