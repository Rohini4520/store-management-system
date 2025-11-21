package com.fullstackintern.store.service;

import com.fullstackintern.store.entity.User;
import com.fullstackintern.store.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public User findByEmail(String email){ return userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("User not found")); }
    public User findById(Long id){ return userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found")); }
    public List<User> getAllUsers(){ return userRepository.findAll(); }
    public User updatePassword(Long id, String newPassword){
        User u=findById(id);
        u.setPassword(encoder.encode(newPassword));
        return userRepository.save(u);
    }
    public User createUser(User u){ u.setPassword(encoder.encode(u.getPassword())); return userRepository.save(u); }
}
