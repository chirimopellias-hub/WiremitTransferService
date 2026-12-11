package com.chirimo.wiremitbackend.controller;

import com.chirimo.wiremitbackend.dto.*;
import com.chirimo.wiremitbackend.entity.TransferStatus;
import com.chirimo.wiremitbackend.security.CustomerPrincipal;
import com.chirimo.wiremitbackend.service.TransferService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class TransferController {
 private final TransferService service;

 public TransferController(TransferService service){
  this.service=service;
 }

 @PostMapping("/transfers")
 @ResponseStatus(HttpStatus.CREATED)
 public TransferResponse create(@AuthenticationPrincipal CustomerPrincipal user,@Valid @RequestBody CreateTransferRequest request){
  return TransferResponse.from(service.create(user.id(),request));
 }

 @GetMapping("/transfers/{id}")
 public TransferResponse get(@AuthenticationPrincipal CustomerPrincipal user,@PathVariable Long id){
  return TransferResponse.from(service.get(user.id(),id));
 }

 @PatchMapping("/transfers/{id}/cancel")
 public TransferResponse cancel(@AuthenticationPrincipal CustomerPrincipal user,@PathVariable Long id){
  return TransferResponse.from(service.cancel(user.id(),id));
 }

 @GetMapping("/customers/me/transfers")
 public List<TransferResponse> list(@AuthenticationPrincipal CustomerPrincipal user,@RequestParam(required=false) TransferStatus status){
  return service.list(user.id(),status).stream().map(TransferResponse::from).toList();
 }
}
