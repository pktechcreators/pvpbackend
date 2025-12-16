package com.ecommerce.pvp.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "stores")
@Data
public class Store {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String code;  // custom store code if you want

    private String address;

    private String city;

    private String pincode;

    @ManyToOne
    @JoinColumn(name = "admin_id", nullable = false)
    private Admin admin;  // who owns this store

    private LocalDateTime createdAt = LocalDateTime.now();

}
