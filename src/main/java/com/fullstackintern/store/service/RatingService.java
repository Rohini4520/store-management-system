package com.fullstackintern.store.service;

import com.fullstackintern.store.dto.RatingRequest;
import com.fullstackintern.store.entity.Rating;
import com.fullstackintern.store.entity.Store;
import com.fullstackintern.store.entity.User;
import com.fullstackintern.store.repository.RatingRepository;
import com.fullstackintern.store.repository.StoreRepository;
import com.fullstackintern.store.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RatingService {
    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;

    @Transactional
    public Rating submitOrUpdate(Long userId, Long storeId, RatingRequest req) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Store store = storeRepository.findById(storeId).orElseThrow(() -> new RuntimeException("Store not found"));
        var existing = ratingRepository.findByUserIdAndStoreId(userId, storeId);
        Rating r;
        if (existing.isPresent()) {
            r = existing.get();
            r.setRating(req.getRating());
        } else {
            r = new Rating();
            r.setUser(user);
            r.setStore(store);
            r.setRating(req.getRating());
        }
        return ratingRepository.save(r);
    }

    public Double getAverage(Long storeId) {
        Double avg = ratingRepository.findAverageByStoreId(storeId);
        return avg == null ? 0.0 : Math.round(avg * 100.0) / 100.0;
    }

    public List<Rating> forStore(Long storeId) { return ratingRepository.findByStoreId(storeId); }
}
