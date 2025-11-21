package com.fullstackintern.store.controller;

import com.fullstackintern.store.entity.Rating;
import com.fullstackintern.store.entity.Store;
import com.fullstackintern.store.entity.User;
import com.fullstackintern.store.repository.StoreRepository;
import com.fullstackintern.store.repository.UserRepository;
import com.fullstackintern.store.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/owner")
@RequiredArgsConstructor
public class OwnerController {
    private final UserRepository userRepo;
    private final StoreRepository storeRepo;
    private final RatingService ratingService;

    @GetMapping("/my-stores")
    public ResponseEntity<?> myStores(Authentication auth) {
        User owner = userRepo.findByEmail(auth.getName()).orElseThrow();
        List<Store> owned = storeRepo.findAll().stream().filter(s->s.getOwner()!=null && s.getOwner().getId().equals(owner.getId())).collect(Collectors.toList());
        var result = owned.stream().map(s->Map.of("id",s.getId(),"name",s.getName(),"average",ratingService.getAverage(s.getId()))).collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/store/{id}/ratings")
    public ResponseEntity<?> storeRatings(@PathVariable Long id, Authentication auth) {
        User owner = userRepo.findByEmail(auth.getName()).orElseThrow();
        Store store = storeRepo.findById(id).orElseThrow();
        if (store.getOwner()==null || !store.getOwner().getId().equals(owner.getId())) return ResponseEntity.status(403).body(Map.of("message","Not your store"));
        List<Rating> ratings = ratingService.forStore(id);
        var res = ratings.stream().map(r->Map.of("userId",r.getUser().getId(),"userName",r.getUser().getName(),"rating",r.getRating())).collect(Collectors.toList());
        return ResponseEntity.ok(res);
    }
}
