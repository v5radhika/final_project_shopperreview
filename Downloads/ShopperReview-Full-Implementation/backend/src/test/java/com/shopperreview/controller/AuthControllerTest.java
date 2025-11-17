package com.shopperreview.controller;

import com.shopperreview.entity.User;
import com.shopperreview.security.JwtUtil;
import com.shopperreview.service.UserService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import org.springframework.http.ResponseEntity;

import java.util.Map;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private AuthController authController;   // Uses real BCrypt encoder (OK)

    private User mockUser;

    @BeforeEach
    void setup() {
        mockUser = new User("john", "john@gmail.com", "rawpass");
        mockUser.setPassword(new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder().encode("rawpass"));
    }

    @Test
    void testRegisterSuccess() {
        when(userService.register(any())).thenReturn(mockUser);

        Map<String,String> body = Map.of(
                "username","john",
                "email","john@gmail.com",
                "password","rawpass"
        );

        ResponseEntity<?> response = authController.register(body);

        assertEquals(200, response.getStatusCode().value());
        User u = (User) response.getBody();
        assertNotNull(u);
        assertNull(u.getPassword()); // Should be removed before returning
    }

    @Test
    void testRegisterFailure() {
        when(userService.register(any())).thenThrow(new IllegalArgumentException("Username exists"));

        Map<String,String> body = Map.of(
                "username","john",
                "email","john@gmail.com",
                "password","rawpass"
        );

        ResponseEntity<?> response = authController.register(body);

        assertEquals(400, response.getStatusCode().value());
        assertTrue(((Map<?,?>) response.getBody()).containsKey("error"));
    }

    @Test
    void testLoginUserNotFound() {
        when(userService.findByUsername("john")).thenReturn(null);

        Map<String,String> body = Map.of("username","john","password","rawpass");

        ResponseEntity<?> response = authController.login(body);

        assertEquals(401, response.getStatusCode().value());
    }

    @Test
    void testLoginInvalidPassword() {
        // user exists but wrong password
        mockUser.setPassword(new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder().encode("correct"));

        when(userService.findByUsername("john")).thenReturn(mockUser);

        Map<String,String> body = Map.of("username","john","password","wrongpass");

        ResponseEntity<?> response = authController.login(body);

        assertEquals(401, response.getStatusCode().value());
    }

    @Test
    void testLoginSuccess() {
        when(userService.findByUsername("john")).thenReturn(mockUser);
        when(jwtUtil.generateToken("john")).thenReturn("TOKEN123");

        Map<String,String> body = Map.of("username","john","password","rawpass");

        ResponseEntity<?> response = authController.login(body);

        assertEquals(200, response.getStatusCode().value());

        Map<?, ?> resBody = (Map<?, ?>) response.getBody();
        assertEquals("TOKEN123", resBody.get("token"));
    }
}
