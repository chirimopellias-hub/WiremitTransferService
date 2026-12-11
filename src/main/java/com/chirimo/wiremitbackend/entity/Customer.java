package com.chirimo.wiremitbackend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Table(name="customers")
@Data
public class Customer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,length=120)
    private String name;

    @Column(nullable=false,unique=true,length=25)
    private String phone;

    @Column(nullable=false,length=255)
    private String address;

    @Column(name="national_id",nullable=false,unique=true,length=80)
    private String nationalId;

    @Column(nullable=false,length=100)
    private String password;

    @Column(name="created_at",nullable=false)
    private Instant createdAt;

    protected Customer() {}

    public Customer(String name,String phone,String address,String nationalId,String password) {
        this.name=name;
        this.phone=phone;
        this.address=address;
        this.nationalId=nationalId;
        this.password=password;
        this.createdAt=Instant.now();
    }

    @PrePersist
    void prePersist(){
        if(createdAt==null) createdAt=Instant.now();
    }
}
