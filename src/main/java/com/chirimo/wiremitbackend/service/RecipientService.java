package com.chirimo.wiremitbackend.service;

import com.chirimo.wiremitbackend.dto.RecipientResponse;
import com.chirimo.wiremitbackend.entity.Customer;
import com.chirimo.wiremitbackend.entity.Recipient;
import com.chirimo.wiremitbackend.repository.CustomerRepository;
import com.chirimo.wiremitbackend.repository.RecipientRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RecipientService {
    private final CustomerRepository customers;
    private final RecipientRepository recipients;

    public RecipientService(CustomerRepository customers, RecipientRepository recipients) {
        this.customers = customers;
        this.recipients = recipients;
    }

    @Transactional
    public RecipientResponse add(Long ownerId, Long targetId) {
        if (ownerId.equals(targetId))
            throw new IllegalArgumentException("You cannot add yourself as a recipient");

        Customer target = customers.findById(targetId)
            .orElseThrow(() -> new EntityNotFoundException("Customer to add was not found"));
        if (recipients.existsByOwnerCustomerIdAndRecipientCustomerIdAndActiveTrue(ownerId, targetId))
            throw new IllegalArgumentException("This recipient is already in your address book");

        Recipient saved = recipients.save(new Recipient(ownerId, targetId));
        return toResponse(saved, target);
    }

    @Transactional(readOnly = true)
    public List<RecipientResponse> list(Long ownerId) {
        return recipients.findByOwnerCustomerIdAndActiveTrueOrderByCreatedAtDesc(ownerId).stream()
            .map(r -> toResponse(r, customers.findById(r.getRecipientCustomerId()).orElseThrow()))
            .toList();
    }

    @Transactional
    public void remove(Long ownerId, Long recipientLinkId) {
        Recipient recipient = recipients.findByIdAndOwnerCustomerIdAndActiveTrue(recipientLinkId, ownerId)
            .orElseThrow(() -> new EntityNotFoundException("Recipient not found in your address book"));
        // Soft removal preserves references from historical transfers.
        recipient.deactivate();
    }

    private RecipientResponse toResponse(Recipient link, Customer target) {
        return new RecipientResponse(link.getId(), target.getId(), target.getName(), target.getPhone(), link.getCreatedAt());
    }
}
