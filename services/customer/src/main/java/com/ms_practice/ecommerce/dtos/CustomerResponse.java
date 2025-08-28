package com.ms_practice.ecommerce.dtos;

import com.ms_practice.ecommerce.entities.Address;

public record CustomerResponse(
        String firstName,
        String lastName,
        String email,
        Address address
) {
}
