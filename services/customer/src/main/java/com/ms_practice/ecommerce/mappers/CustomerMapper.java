package com.ms_practice.ecommerce.mappers;

import com.ms_practice.ecommerce.dtos.CustomerRequest;
import com.ms_practice.ecommerce.dtos.CustomerResponse;
import com.ms_practice.ecommerce.entities.Customer;
import jakarta.validation.Valid;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {
    public Customer toCustomer(@Valid CustomerRequest request) {
        if (request == null) {
            return null;
        }
        Customer customer = new Customer();
        customer.setAddress(request.address());
        customer.setEmail(request.email());
        customer.setFirstName(request.firstName());
        customer.setLastName(request.lastName());
        return customer;
    }

    public CustomerResponse fromCustomer(Customer customer) {
        return new CustomerResponse(
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getAddress()
        );
    }
}
