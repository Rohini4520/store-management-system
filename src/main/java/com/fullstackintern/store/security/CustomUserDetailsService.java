package com.fullstackintern.store.security;

import com.fullstackintern.store.entity.User;
import com.fullstackintern.store.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User u = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found: "+email));
        String role = u.getRole() != null ? u.getRole().name().replace("ROLE_","") : "USER";
        return org.springframework.security.core.userdetails.User.builder().username(u.getEmail()).password(u.getPassword()).roles(role).build();
    }
}
