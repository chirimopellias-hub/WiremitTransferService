package com.chirimo.wiremitbackend.service;

import com.chirimo.wiremitbackend.dto.CreateTransferRequest;
import com.chirimo.wiremitbackend.entity.*;
import com.chirimo.wiremitbackend.repository.RecipientRepository;
import com.chirimo.wiremitbackend.repository.TransferRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class TransferService {
    private final RecipientRepository recipients;
    private final TransferRepository transfers;
    private final FeeCalculator fees;

    public TransferService(RecipientRepository recipients, TransferRepository transfers, FeeCalculator fees) {
        this.recipients = recipients;
        this.transfers = transfers;
        this.fees = fees;
    }

    @Transactional
    public Transfer create(Long customerId, CreateTransferRequest request) {
        // recipientId is the saved-address-book link ID, not an arbitrary customer ID.
        Recipient recipient = recipients.findByIdAndOwnerCustomerIdAndActiveTrue(request.recipientId(), customerId)
            .orElseThrow(() -> new EntityNotFoundException("Recipient not found in your address book"));

        BigDecimal amount = request.amount().setScale(2);
        BigDecimal fee = fees.calculate(amount);
        BigDecimal total = amount.add(fee).setScale(2);
        return transfers.save(new Transfer(customerId, recipient.getId(), amount, fee, total));
    }

    @Transactional(readOnly = true)
    public Transfer get(Long customerId, Long id) {
        return transfers.findByIdAndCustomerId(id, customerId)
            .orElseThrow(() -> new EntityNotFoundException("Transfer not found"));
    }

    @Transactional
    public Transfer cancel(Long customerId, Long id) {
        Transfer transfer = transfers.findOwnedByIdForUpdate(id, customerId)
            .orElseThrow(() -> new EntityNotFoundException("Transfer not found"));

        if (transfer.getStatus() != TransferStatus.PENDING)
            throw new TransferConflictException("Only PENDING transfers can be cancelled");
        transfer.cancel();
        return transfer;
    }

    @Transactional(readOnly = true)
    public List<Transfer> list(Long customerId, TransferStatus status) {
        return status == null ? transfers.findByCustomerIdOrderByCreatedAtDesc(customerId)
            : transfers.findByCustomerIdAndStatusOrderByCreatedAtDesc(customerId, status);
    }
}
