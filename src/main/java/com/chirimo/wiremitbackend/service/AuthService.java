package com.chirimo.wiremitbackend.service;

import com.chirimo.wiremitbackend.dto.*;
import com.chirimo.wiremitbackend.entity.Customer;
import com.chirimo.wiremitbackend.repository.CustomerRepository;
import com.chirimo.wiremitbackend.security.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
 private final CustomerRepository customers;
 private final PasswordEncoder encoder;
 private final AuthenticationManager authenticationManager;
 private final JwtService jwt;

 public AuthService(CustomerRepository customers,PasswordEncoder encoder,AuthenticationManager authenticationManager,JwtService jwt){
  this.customers=customers;
  this.encoder=encoder;
  this.authenticationManager=authenticationManager;
  this.jwt=jwt;
 }

 @Transactional
 public AuthResponse signup(SignupRequest request){
  if(customers.existsByPhone(request.phone()))
   throw new IllegalArgumentException("Phone number is already registered");

  if(customers.existsByNationalId(request.nationalId()))
   throw new IllegalArgumentException("National ID is already registered");

  Customer customer;
  try {
   customer=customers.saveAndFlush(new Customer(request.name().trim(),request.phone().trim(),request.address().trim(),request.nationalId().trim(),encoder.encode(request.password())));
  } catch(DataIntegrityViolationException ex){
   throw new IllegalArgumentException("Phone number or national ID is already registered");}
  return tokenFor(CustomerPrincipal.from(customer));
 }

 public AuthResponse signin(SigninRequest request){
  var authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.phone(),request.password()));
  return tokenFor((CustomerPrincipal)authentication.getPrincipal());
 }
 private AuthResponse tokenFor(CustomerPrincipal principal){
  var customer=customers.findById(principal.id()).orElseThrow();
  return new AuthResponse(jwt.issue(principal),"Bearer",jwt.ttlSeconds(),new AuthResponse.CustomerProfile(customer.getId(),customer.getName(),customer.getPhone()));
 }
}
