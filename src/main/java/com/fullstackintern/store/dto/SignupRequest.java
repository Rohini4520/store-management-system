package com.fullstackintern.store.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class SignupRequest {
    @NotBlank @Size(min=20, max=60) private String name;
    @NotBlank @Email private String email;
    @Size(max=400) private String address;
    @NotBlank @Pattern(regexp = "^(?=.*[A-Z])(?=.*[^A-Za-z0-9]).{8,16}$", message="Password must be 8-16 chars with uppercase and special char") private String password;
}
