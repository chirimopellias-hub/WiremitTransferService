package com.chirimo.wiremitbackend.dto;

import com.chirimo.wiremitbackend.entity.Customer;

public record CustomerProfileResponse(Long id, String name, String phone, String address) {
    public static CustomerProfileResponse from(Customer customer) {
        return new CustomerProfileResponse(customer.getId(), customer.getName(), customer.getPhone(), customer.getAddress());
    }
}
