package com.chirimo.wiremitbackend.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record CreateTransferRequest(
 @NotNull @Positive Long recipientId,
 @NotNull @DecimalMin("10.00") @DecimalMax("1000.00") @Digits(integer=4,fraction=2) BigDecimal amount
) {}
