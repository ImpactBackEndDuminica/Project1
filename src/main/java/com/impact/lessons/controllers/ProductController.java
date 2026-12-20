package com.impact.lessons.controllers;

import com.impact.lessons.Entity.ProductEntity;
import com.impact.lessons.dto.ProductResponseDTO;
import com.impact.lessons.services.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/all")
    public List<ProductEntity> getAllProducts(){
        return  productService.getAllProducts();

    }

    @GetMapping("/{id}")
    public  ProductEntity getProductsById(@PathVariable long id){
        return  productService.getProductById(id);

    }
    @GetMapping("/category/{category}")
    public  List<ProductEntity> getProductsByCategory(@PathVariable String category){
        return  productService.getProductsByCategory(category);

    }

}