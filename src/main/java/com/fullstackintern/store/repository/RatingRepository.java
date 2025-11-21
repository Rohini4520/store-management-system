package com.fullstackintern.store.repository;

import com.fullstackintern.store.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    @Query("SELECT AVG(r.rating) FROM Rating r WHERE r.store.id = :storeId")
    Double findAverageByStoreId(@Param("storeId") Long storeId);

    Optional<Rating> findByUserIdAndStoreId(Long userId, Long storeId);
    List<Rating> findByStoreId(Long storeId);
    List<Rating> findByUserId(Long userId);
}
