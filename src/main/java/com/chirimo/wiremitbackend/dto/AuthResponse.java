package com.chirimo.wiremitbackend.dto;

public record AuthResponse(String accessToken,String tokenType,long expiresInSeconds,CustomerProfile customer) {
 public record CustomerProfile(Long id,String name,String phone) {}
}
