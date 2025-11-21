package com.fullstackintern.store.controller;

import com.fullstackintern.store.dto.StoreResponse;
import com.fullstackintern.store.service.RatingService;
import com.fullstackintern.store.service.StoreService;
import com.fullstackintern.store.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/stores")
@RequiredArgsConstructor
public class StoreController {

    private final StoreService storeService;
    private final RatingService ratingService;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<?> list(@RequestParam(required = false) String name,
                                  @RequestParam(required = false) String address,
                                  Authentication auth) {

        Long userId = null;

        // Get logged-in user ID
        if (auth != null) {
            var u = userRepository.findByEmail(auth.getName()).orElse(null);
            if (u != null) userId = u.getId();
        }

        List<StoreResponse> stores = storeService.list(name, address);

        if (userId != null) {

            Long finalUserId = userId; // ✅ MUST be after userId is set

            stores = stores.stream().map(s -> {
                Integer myRating = ratingService.forStore(s.getId())
                        .stream()
                        .filter(r -> r.getUser().getId().equals(finalUserId))  // use final copy
                        .findFirst()
                        .map(r -> r.getRating())
                        .orElse(null);

                s.setMyRating(myRating);
                return s;
            }).collect(Collectors.toList());
        }

        return ResponseEntity.ok(Map.of("content", stores));
    }
}