package com.chirimo.wiremitbackend.security;

import com.chirimo.wiremitbackend.entity.Customer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;

public record CustomerPrincipal(Long id,String phone,String passwordHash) implements UserDetails {

 public static CustomerPrincipal from(Customer c){
  return new CustomerPrincipal(c.getId(),c.getPhone(),c.getPassword());
 }

 @Override
 public Collection<? extends GrantedAuthority> getAuthorities(){
  return List.of(new SimpleGrantedAuthority("ROLE_CUSTOMER"));
 }

 @Override
 public String getPassword(){
  return passwordHash;
 }

 @Override
 public String getUsername(){
  return phone;
 }
}
