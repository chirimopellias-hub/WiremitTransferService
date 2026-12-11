package com.chirimo.wiremitbackend.controller;

import  com.chirimo.wiremitbackend.entity.Customer;
import com.chirimo.wiremitbackend.entity.Recipient;
import com.chirimo.wiremitbackend.repository.CustomerRepository;
import com.chirimo.wiremitbackend.repository.RecipientRepository;
import com.chirimo.wiremitbackend.repository.TransferRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TransferApiIntegrationTest {
    @Autowired
    MockMvc mockMvc;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    RecipientRepository recipientRepository;

    @Autowired
    TransferRepository transferRepository;

    private Long customerId;
    private Long recipientId;

    @BeforeEach
    void setUp() {
        transferRepository.deleteAll();
        recipientRepository.deleteAll();
        customerRepository.deleteAll();
        Customer customer = customerRepository.save(new Customer("Tariro", "0773126754", "1204 Nyati","09876","123"));
        Recipient recipient = recipientRepository.save(new Recipient(customer.getId(), (long) 2));
        customerId = customer.getId();
        recipientId = recipient.getId();
    }

    @Test
    void createsTransferAndReturns201() throws Exception {
        String body = "{\"customerId\":" + customerId + ",\"recipientId\":" + recipientId + ",\"amount\":100.00}";
        mockMvc.perform(post("/transfers").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.fee").value(3.0))
                .andExpect(jsonPath("$.total").value(103.0))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    @Test
    void rejectsAmountBelowMinimum() throws Exception {
        String body = "{\"customerId\":" + customerId + ",\"recipientId\":" + recipientId + ",\"amount\":9.99}";
        mockMvc.perform(post("/transfers").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").exists());
    }

    @Test
    void returns404ForMissingTransfer() throws Exception {
        mockMvc.perform(get("/transfers/999999"))
                .andExpect(status().isNotFound());
    }
}
