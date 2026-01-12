package com.ecommerce.pvp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.pvp.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {


}
