package com.chirimo.wiremitbackend.service;

import org.springframework.stereotype.Component;
import java.math.*;

@Component
public class FeeCalculator {
 private static final BigDecimal RATE=new BigDecimal("0.03");
 private static final BigDecimal MINIMUM=new BigDecimal("2.00");

 public BigDecimal calculate(BigDecimal amount){
  if(amount==null || amount.compareTo(BigDecimal.ZERO)<=0) throw new IllegalArgumentException("Amount must be positive");
  BigDecimal percentage=amount.multiply(RATE).setScale(2,RoundingMode.HALF_UP);
  return percentage.max(MINIMUM).setScale(2,RoundingMode.UNNECESSARY);
 }
}
