package com.hotel.reservation;

import com.hotel.reservation.repository.UserRepository;
import com.hotel.reservation.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class RepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFetchUsers() {
        List<User> users = userRepository.findAll();
        users.forEach(u -> System.out.println(u.getUsername()));
    }
}
