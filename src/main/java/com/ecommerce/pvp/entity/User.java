package com.ecommerce.pvp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.time.LocalDateTime;

// import com.ecommerce.pvp.auth.model.RoleType;
 import com.ecommerce.pvp.auth.model.LoginType;  // Import the LoginType enum
import com.ecommerce.pvp.auth.model.Role;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String mobile;

    @Column(unique = true)
    private String username;

    private String password; // later we hash

    private Boolean isActive = true;

    private int roles;

    private LocalDateTime createdAt = LocalDateTime.now();

     private LocalDateTime updatedAt = LocalDateTime.now();

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

}