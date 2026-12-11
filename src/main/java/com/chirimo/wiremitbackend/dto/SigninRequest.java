package com.chirimo.wiremitbackend.dto;

import jakarta.validation.constraints.NotBlank;

public record SigninRequest(@NotBlank String phone,@NotBlank String password) {}
