package com.chirimo.wiremitbackend.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtService {
 private final SecretKey key; private final long ttlSeconds;

 public JwtService(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.ttl-seconds:3600}") long ttlSeconds){
  byte[] bytes=secret.getBytes(StandardCharsets.UTF_8);
  if(bytes.length<32) throw new IllegalArgumentException("app.jwt.secret must be at least 32 bytes");
  this.key=Keys.hmacShaKeyFor(bytes);this.ttlSeconds=ttlSeconds;
 }

 public String issue(CustomerPrincipal user){Instant now=Instant.now();return Jwts.builder()
  .subject(user.getUsername()).claim("customerId",user.id()).issuedAt(Date.from(now))
  .expiration(Date.from(now.plusSeconds(ttlSeconds))).signWith(key).compact();}

 public Claims parse(String token){
  return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
 }

 public long ttlSeconds(){
  return ttlSeconds;
 }
}
