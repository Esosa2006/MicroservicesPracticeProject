package com.ms_practice.ecommerce.services;

import com.ms_practice.ecommerce.CustomerRepository;
import com.ms_practice.ecommerce.dtos.CustomerRequest;
import com.ms_practice.ecommerce.dtos.CustomerResponse;
import com.ms_practice.ecommerce.entities.Customer;
import com.ms_practice.ecommerce.exceptions.CustomerNotFoundException;
import com.ms_practice.ecommerce.mappers.CustomerMapper;
import jakarta.validation.Valid;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    @Autowired
    public CustomerService(CustomerRepository repository, CustomerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Long createCustomer(@Valid CustomerRequest request) {
        Customer customer = repository.save(mapper.toCustomer(request));
        return customer.getId();
    }

    public void updateCustomer(@Valid CustomerRequest request) {
        Customer customer = repository.findByEmail(request.email());
        if (customer == null) {
            throw new CustomerNotFoundException("Customer not found");
        }
        mergerCustomer(customer,request);
        repository.save(customer);
    }

    private void mergerCustomer(Customer customer, @Valid CustomerRequest request) {
        if (StringUtils.isNotBlank(request.firstName())){
            customer.setFirstName(request.firstName());
        }
        if (StringUtils.isNotBlank(request.lastName())){
            customer.setLastName(request.lastName());
        }
        if (StringUtils.isNotBlank(request.email())){
            customer.setEmail(request.email());
        }
        if (request.address() != null){
            customer.setAddress(request.address());
        }
    }

    public List<CustomerResponse> findAllCustomers() {
        return repository.findAll().stream().map(mapper::fromCustomer).toList();
    }

    public Boolean existsById(Long customerId) {
        return repository.findById(customerId).isPresent();
    }

    public CustomerResponse findById(Long customerId) {
        return repository.findById(customerId).map(mapper::fromCustomer).orElseThrow(() -> new CustomerNotFoundException("Customer is not found in the repository"));
    }

    public void deleteById(Long customerId) {
        repository.deleteById(customerId);
    }
}
