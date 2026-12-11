package com.chirimo.wiremitbackend.dto;

import com.chirimo.wiremitbackend.entity.*;
import java.math.BigDecimal;
import java.time.Instant;

public record TransferResponse(Long id,Long customerId,Long recipientId,BigDecimal amount,BigDecimal fee,BigDecimal total,TransferStatus status,Instant createdAt) {
 public static TransferResponse from(Transfer t){return new TransferResponse(t.getId(),t.getCustomerId(),t.getRecipientId(),t.getAmount(),t.getFee(),t.getTotal(),t.getStatus(),t.getCreatedAt());}
}
