package com.fullstackintern.store.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RatingRequest {
    @NotNull @Min(1) @Max(5) private Integer rating;
}
