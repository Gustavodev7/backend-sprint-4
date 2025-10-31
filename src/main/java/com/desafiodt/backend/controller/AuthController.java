package com.desafiodt.backend.controller;

import com.desafiodt.backend.security.jwt.JwtUtil;
import com.desafiodt.backend.user.UserEntity;
import com.desafiodt.backend.user.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserEntity user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return ResponseEntity.ok("Usuário registrado com sucesso!");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserEntity user) {
        Optional<UserEntity> existing = userRepository.findByUsername(user.getUsername());
        if (existing.isPresent()) {
            UserEntity dbUser = existing.get();
            if (passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
                // ✅ Usa método correto (sem erro de parâmetros)
                String token = jwtUtil.generateToken(dbUser.getUsername());
                return ResponseEntity.ok(token);
            }
        }
        return ResponseEntity.status(401).body("Credenciais inválidas");
    }
}