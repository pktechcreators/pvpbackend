package com.ecommerce.pvp.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.pvp.dtos.CategoryCreateRequest;
import com.ecommerce.pvp.dtos.ProductCreateRequest;
import com.ecommerce.pvp.dtos.SpecRequest;
import com.ecommerce.pvp.dtos.SubCategoryCreateRequest;
import com.ecommerce.pvp.entity.Category;
import com.ecommerce.pvp.entity.Product;
import com.ecommerce.pvp.entity.ProductSpecification;
import com.ecommerce.pvp.entity.SubCategory;
import com.ecommerce.pvp.repository.CategoryRepository;
import com.ecommerce.pvp.repository.ProductRepository;
import com.ecommerce.pvp.repository.ProductSpecificationRepository;
import com.ecommerce.pvp.repository.SubCategoryRepository;

@Service
public class ProductService {
    @Autowired 
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired 
    private ProductSpecificationRepository productSpecificationRepository;

    @Autowired 
    private SubCategoryRepository subCategoryRepository;
    
    public Category createCategory(CategoryCreateRequest request) {
        Category category = new Category();
        category.setCategoryName(request.getCategoryName());
        category.setCategoryImage(request.getCategoryImage());
        category.setIsActive(request.getIsActive());
        return categoryRepository.save(category);
    }

   public SubCategory createSubCategory(SubCategoryCreateRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        SubCategory subCategory = new SubCategory();
        subCategory.setSubCategoryName(request.getSubCategoryName());
        subCategory.setSubCategoryImage(request.getSubCategoryImage());
        subCategory.setCategory(category);
        subCategory.setIsActive(request.getIsActive());

        return subCategoryRepository.save(subCategory);
    }

    @Transactional
    public Product createProduct(ProductCreateRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        SubCategory subCategory = subCategoryRepository.findById(request.getSubCategoryId())
                .orElseThrow(() -> new RuntimeException("SubCategory not found"));

        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setDescription(request.getDescription());
        product.setCategory(category);
        product.setSubCategory(subCategory);
        product.setPrice(request.getPrice());
        product.setDiscount(request.getDiscount());
        product.setFinalPrice(request.getFinalPrice());
        product.setStock(request.getStock());
        product.setProductImage(request.getProductImage());
        product.setIsActive(true);
        product.setCreatedAt(LocalDateTime.now());

        Product savedProduct = productRepository.save(product);

        if (request.getSpecifications() != null && !request.getSpecifications().isEmpty()) {
            for (SpecRequest specReq : request.getSpecifications()) {
                ProductSpecification spec = new ProductSpecification();
                spec.setProduct(savedProduct);
                spec.setSpecName(specReq.getSpecName());
                spec.setSpecValue(specReq.getSpecValue());
                productSpecificationRepository.save(spec);
            }
        }

        return savedProduct;
    }

}
