package com.hotel.reservation.service;

import com.hotel.reservation.model.User;

public interface AuthService {
    User login(String username, String password);
}
