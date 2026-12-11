package com.chirimo.wiremitbackend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Table(name = "recipients", uniqueConstraints = {
    @UniqueConstraint(name = "uq_recipient_owner_id", columnNames = {"owner_customer_id", "id"})
})
@Data
public class Recipient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "owner_customer_id", nullable = false)
    private Long ownerCustomerId;

    @Column(name = "recipient_customer_id", nullable = false)
    private Long recipientCustomerId;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected Recipient() {}
    public Recipient(Long ownerCustomerId, Long recipientCustomerId) {
        this.ownerCustomerId = ownerCustomerId;
        this.recipientCustomerId = recipientCustomerId;
        this.createdAt = Instant.now();
    }



    @PrePersist void prePersist() {
        if (createdAt == null) createdAt = Instant.now();
    }

    public void deactivate() {
        this.active = false;
    }
}
