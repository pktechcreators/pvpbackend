package com.ecommerce.pvp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.pvp.entity.ProductSpecification;

public interface ProductSpecificationRepository extends JpaRepository<ProductSpecification, Integer> {

}
