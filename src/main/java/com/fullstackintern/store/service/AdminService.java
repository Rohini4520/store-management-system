package com.fullstackintern.store.service;

import com.fullstackintern.store.entity.Store;
import com.fullstackintern.store.entity.User;
import com.fullstackintern.store.repository.RatingRepository;
import com.fullstackintern.store.repository.StoreRepository;
import com.fullstackintern.store.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final RatingRepository ratingRepository;

    public Map<String, Long> dashboardCounts() {
        return Map.of("totalUsers", userRepository.count(),
                "totalStores", storeRepository.count(),
                "totalRatings", ratingRepository.count());
    }

    public List<User> listUsers() {
        return userRepository.findAll(); }

    public List<Store> listStores() {
        return storeRepository.findAll();
    }

    public User createUser(User u) {
        return userRepository.save(u);
    }

    public Store createStore(Store s) {
        return storeRepository.save(s);
    }
}
