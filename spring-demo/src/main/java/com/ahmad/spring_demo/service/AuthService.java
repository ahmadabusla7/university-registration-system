package com.ahmad.spring_demo.service;


import com.ahmad.spring_demo.dto.auth.LoginRequest;
import com.ahmad.spring_demo.dto.auth.RegisterRequest;
import com.ahmad.spring_demo.model.User;
import com.ahmad.spring_demo.repository.UserRepository;
import com.ahmad.spring_demo.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository , PasswordEncoder passwordEncoder ,JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String login(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean ok = passwordEncoder.matches(request.getPassword(), user.getPassword());

        if (!ok) {
            throw new RuntimeException("Bad credentials");
        }
        return jwtService.generateToken(user.getUsername());
    }



    public void register(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);
    }
}
