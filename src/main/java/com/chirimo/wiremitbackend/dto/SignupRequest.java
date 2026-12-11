package com.chirimo.wiremitbackend.dto;
import jakarta.validation.constraints.*;

public record SignupRequest(
 @NotBlank @Size(max=120) String name,
 @NotBlank @Pattern(regexp="^\\+?[0-9]{8,15}$",message="phone must contain 8 to 15 digits and optional leading +") String phone,
 @NotBlank @Size(max=255) String address,
 @NotBlank @Size(min=5,max=80) String nationalId,
 @NotBlank @Size(min=12,max=72) String password
) {}
