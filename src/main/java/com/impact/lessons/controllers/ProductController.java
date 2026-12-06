package com.impact.lessons.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/all")
    public  List<ProductResponseDTO> getAllProducts(){
        return  productService.getAllProducts();

    }

    @GetMapping("/{id}")
    public  ProductResponseDTO getProductsById(@PathVariable long id){
        return  productService.getProductsById(id);

    }
    @GetMapping("/category/{id}")
    public  List<ProductResponseDTO> getProductsByCategory(@PathVariable long idCategory){
        return  productService.getProductsByCategory(idCategory);

    }

}