package com.ecommerce.pvp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.pvp.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    
    Optional<Admin> findByUserId(Long userId);
    long countByType(com.ecommerce.pvp.enums.AdminType type);
}

