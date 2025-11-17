package com.shopperreview.controller;

import com.shopperreview.entity.User;
import com.shopperreview.security.JwtUtil;
import com.shopperreview.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthController(UserService userService, JwtUtil jwtUtil){ this.userService = userService; this.jwtUtil = jwtUtil; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String,String> body){
        String username = body.get("username"), email = body.get("email"), password = body.get("password");
        User u = new User(username,email,password);
        try { User saved = userService.register(u); saved.setPassword(null); return ResponseEntity.ok(saved); }
        catch(Exception e){ return ResponseEntity.badRequest().body(Map.of("error", e.getMessage())); }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body){
        String username = body.get("username"), password = body.get("password");
        User u = userService.findByUsername(username);
        if(u == null) return ResponseEntity.status(401).body(Map.of("error","Invalid credentials"));
        if(!passwordEncoder.matches(password, u.getPassword())) return ResponseEntity.status(401).body(Map.of("error","Invalid credentials"));
        String token = jwtUtil.generateToken(u.getUsername());
        return ResponseEntity.ok(Map.of("token", token));
    }
}
