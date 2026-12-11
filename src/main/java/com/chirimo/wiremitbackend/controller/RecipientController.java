package com.chirimo.wiremitbackend.controller;

import com.chirimo.wiremitbackend.dto.AddRecipientRequest;
import com.chirimo.wiremitbackend.dto.RecipientResponse;
import com.chirimo.wiremitbackend.security.CustomerPrincipal;
import com.chirimo.wiremitbackend.service.RecipientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recipients")
public class RecipientController {
    private final RecipientService service;
    public RecipientController(RecipientService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecipientResponse add(@AuthenticationPrincipal CustomerPrincipal user,@Valid @RequestBody AddRecipientRequest request) {
        return service.add(user.id(), request.recipientCustomerId());
    }

    @GetMapping
    public List<RecipientResponse> list(@AuthenticationPrincipal CustomerPrincipal user) {
        return service.list(user.id());
    }

    @DeleteMapping("/{recipientLinkId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@AuthenticationPrincipal CustomerPrincipal user, @PathVariable Long recipientLinkId) {
        service.remove(user.id(), recipientLinkId);
    }
}
