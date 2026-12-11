package com.chirimo.wiremitbackend.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
 private final JwtService jwt;
 private final UserDetailsService users;

 public JwtAuthenticationFilter(JwtService jwt,UserDetailsService users){
  this.jwt=jwt;this.users=users;
 }

 @Override
 protected void doFilterInternal(HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain chain)throws ServletException,IOException{
  String header=request.getHeader("Authorization");
  if(header!=null && header.startsWith("Bearer ") && SecurityContextHolder.getContext().getAuthentication()==null){
   try { Claims claims=jwt.parse(header.substring(7)); UserDetails user=users.loadUserByUsername(claims.getSubject());
    if(user instanceof CustomerPrincipal principal && principal.id().equals(claims.get("customerId",Long.class))){
     var auth=new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities());
     auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
     SecurityContextHolder.getContext().setAuthentication(auth);
    }
   } catch(RuntimeException ignored){ SecurityContextHolder.clearContext(); }
  }
  chain.doFilter(request,response);
 }
}
