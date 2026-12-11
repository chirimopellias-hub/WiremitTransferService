package com.chirimo.wiremitbackend.security;

import com.chirimo.wiremitbackend.repository.CustomerRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomerUserDetailsService implements UserDetailsService {
 private final CustomerRepository customers;

 public CustomerUserDetailsService(CustomerRepository customers){
  this.customers=customers;
 }

 @Override public UserDetails loadUserByUsername(String phone){
  return customers.findByPhone(phone).map(CustomerPrincipal::from)
   .orElseThrow(()->new UsernameNotFoundException("Invalid phone or password"));
 }
}
