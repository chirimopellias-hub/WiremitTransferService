package com.chirimo.wiremitbackend.controller;

import com.chirimo.wiremitbackend.dto.*;
import com.chirimo.wiremitbackend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
 private final AuthService auth;

 public AuthController(AuthService auth){this.auth=auth;}

 @PostMapping("/signup")
 @ResponseStatus(HttpStatus.CREATED)
 public AuthResponse signup(@Valid @RequestBody SignupRequest request){
  return auth.signup(request);
 }

 @PostMapping("/signin")
 public AuthResponse signin(@Valid @RequestBody SigninRequest request){
  return auth.signin(request);
 }
}
