package com.fullstackintern.store.service;

import com.fullstackintern.store.dto.SignupRequest;
import com.fullstackintern.store.entity.Role;
import com.fullstackintern.store.entity.User;
import com.fullstackintern.store.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public User signup(SignupRequest req) {
        if (userRepository.findByEmail(req.getEmail()).isPresent()) throw new RuntimeException("Email exists");
        User u = new User();
        u.setName(req.getName());
        u.setEmail(req.getEmail());
        u.setAddress(req.getAddress());
        u.setPassword(encoder.encode(req.getPassword()));
        u.setRole(Role.ROLE_USER);
        return userRepository.save(u);
    }
}
