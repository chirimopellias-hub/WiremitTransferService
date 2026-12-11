package com.chirimo.wiremitbackend.dto;

import java.time.Instant;

public record RecipientResponse(Long id,Long recipientCustomerId,String name,String phone,Instant createdAt) {}
