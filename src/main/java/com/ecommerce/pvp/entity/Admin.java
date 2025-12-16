package com.ecommerce.pvp.entity;

import java.time.LocalDateTime;

import com.ecommerce.pvp.enums.AdminType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "admins")
@Data
public class Admin {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Each admin is linked to exactly one User
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Enumerated(EnumType.STRING)
    private AdminType type; // SUPER_ADMIN or ADMIN

    // Who created this admin (for SUPER_ADMIN-created admins)
    @ManyToOne
    @JoinColumn(name = "created_by_admin_id")
    private Admin createdBy;

    private LocalDateTime createdAt = LocalDateTime.now();

}
