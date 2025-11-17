package com.shopperreview.service;

import com.shopperreview.entity.User;
import com.shopperreview.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository){ this.userRepository = userRepository; }

    public User register(User user){
        if(userRepository.existsByUsername(user.getUsername())) throw new IllegalArgumentException("Username exists");
        if(userRepository.existsByEmail(user.getEmail())) throw new IllegalArgumentException("Email exists");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User findByUsername(String username){ return userRepository.findByUsername(username).orElse(null); }
}
