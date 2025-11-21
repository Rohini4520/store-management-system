package com.fullstackintern.store.dto;

import lombok.Data;
@Data
public class StoreResponse {
    private Long id;
    private String name;
    private String email;
    private String address;
    private Double averageRating;
    private Integer myRating;
}
