package com.fullstackintern.store.config;

import com.fullstackintern.store.entity.Role;
import com.fullstackintern.store.entity.Store;
import com.fullstackintern.store.entity.User;
import com.fullstackintern.store.repository.StoreRepository;
import com.fullstackintern.store.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader {
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final PasswordEncoder encoder;

    @PostConstruct
    public void load() {
        if (userRepository.count()==0) {
            User admin=new User(); admin.setName("System Administrator Example Long Name"); admin.setEmail("admin@example.com"); admin.setPassword(encoder.encode("Admin@1234")); admin.setRole(Role.ROLE_ADMIN); admin.setAddress("Admin address"); userRepository.save(admin);
            User owner=new User(); owner.setName("Store Owner Example Long Name"); owner.setEmail("owner@example.com"); owner.setPassword(encoder.encode("Owner@1234")); owner.setRole(Role.ROLE_STORE_OWNER); owner.setAddress("Owner address"); userRepository.save(owner);
            Store s=new Store(); s.setName("Sample Store"); s.setEmail("store@example.com"); s.setAddress("100 Market"); s.setOwner(owner); storeRepository.save(s);
        }
    }
}
