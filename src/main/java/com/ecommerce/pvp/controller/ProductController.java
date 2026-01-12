package com.ecommerce.pvp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.pvp.dtos.CategoryCreateRequest;
import com.ecommerce.pvp.dtos.ProductCreateRequest;
import com.ecommerce.pvp.dtos.SubCategoryCreateRequest;
import com.ecommerce.pvp.entity.Category;
import com.ecommerce.pvp.entity.Product;
import com.ecommerce.pvp.entity.SubCategory;
import com.ecommerce.pvp.service.ProductService;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    @Autowired 
    private ProductService productService;

    @PostMapping("/createcategory")
    public ResponseEntity<?> createCategory(@RequestBody CategoryCreateRequest request) {
        Category category = productService.createCategory(request);
        return ResponseEntity.ok(category);
    }

    @PostMapping("/subcategory")
    public ResponseEntity<?> createSubCategory(@RequestBody SubCategoryCreateRequest request) {
        SubCategory subCategory = productService.createSubCategory(request);
        return ResponseEntity.ok(subCategory);
    }
     
    
    @PostMapping("/create")
    public ResponseEntity<?> createProduct(@RequestBody ProductCreateRequest request) {
        Product product = productService.createProduct(request);
        return ResponseEntity.ok(product);
    }
    


}
