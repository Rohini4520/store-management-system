package com.fullstackintern.store.controller;

import com.fullstackintern.store.dto.RatingRequest;
import com.fullstackintern.store.entity.User;
import com.fullstackintern.store.service.RatingService;
import com.fullstackintern.store.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/stores")
@RequiredArgsConstructor
public class RatingController {
    private final RatingService ratingService;
    private final UserRepository userRepository;

    @PostMapping("/{storeId}/rating")
    public ResponseEntity<?> submit(@PathVariable Long storeId, @Valid @RequestBody RatingRequest req, Authentication auth) {
        User u = userRepository.findByEmail(auth.getName()).orElseThrow();
        var r = ratingService.submitOrUpdate(u.getId(), storeId, req);
        Double avg = ratingService.getAverage(storeId);
        return ResponseEntity.ok(Map.of("message","Rating saved","average",avg,"rating",r.getRating()));
    }
}
