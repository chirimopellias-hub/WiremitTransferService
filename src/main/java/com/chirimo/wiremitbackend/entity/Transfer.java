package com.chirimo.wiremitbackend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name="transfers")
@Data
public class Transfer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;

 @Column(name="customer_id",nullable=false)
 private Long customerId;

 @Column(name="recipient_id",nullable=false)
 private Long recipientId;

 @Column(nullable=false,precision=12,scale=2)
 private BigDecimal amount;

 @Column(nullable=false,precision=12,scale=2)
 private BigDecimal fee;

 @Column(nullable=false,precision=12,scale=2)
 private BigDecimal total;

 @Enumerated(EnumType.STRING)
 @Column(nullable=false,length=12)
 private TransferStatus status;

 @Column(name="created_at",nullable=false)
 private Instant createdAt;

 protected Transfer() {}

 public Transfer(Long customerId,Long recipientId,BigDecimal amount,BigDecimal fee,BigDecimal total){
  this.customerId=customerId;this.recipientId=recipientId;this.amount=amount;this.fee=fee;this.total=total;this.status=TransferStatus.PENDING;this.createdAt=Instant.now();
 }

 @PrePersist void prePersist(){
  if(createdAt==null)createdAt=Instant.now();
 }

 public void cancel(){
  status=TransferStatus.CANCELLED;
 }
}
