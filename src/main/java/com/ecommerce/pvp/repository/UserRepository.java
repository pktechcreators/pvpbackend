package com.ecommerce.pvp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.pvp.auth.model.Role;
import com.ecommerce.pvp.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    User findByMobile(String mobile);
   boolean existsByRoles(int roles);
   Optional<User> findByUsername(String username);

}
