package com.chirimo.wiremitbackend.controller;

import com.chirimo.wiremitbackend.dto.CustomerProfileResponse;
import com.chirimo.wiremitbackend.repository.CustomerRepository;
import com.chirimo.wiremitbackend.security.CustomerPrincipal;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customers;

    public CustomerController(CustomerRepository customers) {
        this.customers = customers;
    }

    @GetMapping("/me")
    public CustomerProfileResponse me(@AuthenticationPrincipal CustomerPrincipal user) {
        return customers.findById(user.id()).map(CustomerProfileResponse::from)
            .orElseThrow(() -> new EntityNotFoundException("Customer not found"));
    }
}
