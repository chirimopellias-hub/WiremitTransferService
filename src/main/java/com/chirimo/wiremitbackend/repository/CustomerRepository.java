package com.chirimo.wiremitbackend.repository;

import  com.chirimo.wiremitbackend.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
 Optional<Customer> findByPhone(String phone);
 boolean existsByPhone(String phone);
 boolean existsByNationalId(String nationalId);
}
