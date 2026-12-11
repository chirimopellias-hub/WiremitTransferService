package com.chirimo.wiremitbackend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AddRecipientRequest(@NotNull @Positive Long recipientCustomerId) {}
