package com.ms_practice.ecommerce.dtos;

import com.ms_practice.ecommerce.entities.Address;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record CustomerRequest(
        @NotNull(message = "Customer firstname is required")
        String firstName,
        @NotNull(message = "Customer lastname is required")
        String lastName,
        @NotNull(message = "Customer email is required")
        @Email(message = "Invalid email address")
        String email,
        @NotNull(message = "Customer firstname is required")
        Address address
) {
}
