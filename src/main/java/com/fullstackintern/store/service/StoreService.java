package com.fullstackintern.store.service;

import com.fullstackintern.store.dto.StoreResponse;
import com.fullstackintern.store.entity.Store;
import com.fullstackintern.store.repository.RatingRepository;
import com.fullstackintern.store.repository.StoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoreService {
    private final StoreRepository storeRepository;
    private final RatingRepository ratingRepository;

    public Store create(Store s){ return storeRepository.save(s); }

    public List<StoreResponse> list(String name, String address) {
        var stores = storeRepository.findByNameContainingIgnoreCaseAndAddressContainingIgnoreCase(name==null?"":name, address==null?"":address);
        return stores.stream().map(s->{
            StoreResponse r=new StoreResponse();
            r.setId(s.getId()); r.setName(s.getName()); r.setAddress(s.getAddress()); r.setEmail(s.getEmail());
            Double avg = ratingRepository.findAverageByStoreId(s.getId());
            r.setAverageRating(avg==null?0.0:Math.round(avg*100.0)/100.0);
            return r;
        }).collect(Collectors.toList());
    }

    public Store find(Long id){ return storeRepository.findById(id).orElseThrow(()->new RuntimeException("Store not found")); }
}
