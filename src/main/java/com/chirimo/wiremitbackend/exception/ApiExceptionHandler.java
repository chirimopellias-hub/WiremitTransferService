package com.chirimo.wiremitbackend.exception;

import com.chirimo.wiremitbackend.service.TransferConflictException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.*;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(MethodArgumentNotValidException.class)
 ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex){
  Map<String,String> errors=new LinkedHashMap<>();ex.getBindingResult().getFieldErrors().forEach(e->errors.put(e.getField(),e.getDefaultMessage()));
  return ResponseEntity.badRequest().body(Map.of("status",400,"error","Bad Request","messages",errors));
 }
 @ExceptionHandler({IllegalArgumentException.class,MethodArgumentTypeMismatchException.class})
 ResponseEntity<Map<String,Object>> badRequest(Exception ex){return body(HttpStatus.BAD_REQUEST,ex.getMessage());}

 @ExceptionHandler(EntityNotFoundException.class) ResponseEntity<Map<String,Object>> notFound(Exception ex){return body(HttpStatus.NOT_FOUND,ex.getMessage());}

 @ExceptionHandler(TransferConflictException.class) ResponseEntity<Map<String,Object>> conflict(Exception ex){return body(HttpStatus.CONFLICT,ex.getMessage());}

 @ExceptionHandler(BadCredentialsException.class) ResponseEntity<Map<String,Object>> unauthorized(){return body(HttpStatus.UNAUTHORIZED,"Invalid phone or password");}
 private ResponseEntity<Map<String,Object>> body(HttpStatus status,String message){return ResponseEntity.status(status).body(Map.of("status",status.value(),"error",status.getReasonPhrase(),"message",message==null?"Request failed":message));}
}
