package com.impact.lessons.services;

import com.impact.lessons.Entity.ProductEntity;
import com.impact.lessons.Repository.CartRepository;
import com.impact.lessons.Repository.OrderRepository;
import com.impact.lessons.Repository.ProductRepository;
import com.impact.lessons.dto.ProductResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public  ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
    }

    public List<ProductEntity> getAllProducts(){
        return  productRepository.findAll();
    }
    public ProductEntity getProductById(Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }
    public List<ProductEntity> getProductsByCategory(String category){
        return productRepository.findByCategory(category);
    }

    public ProductEntity createProduct(ProductEntity product){
        product.setAvailable(product.getStock() >0);
        return productRepository.save(product);
    }

    public ProductEntity updateProduct(Long id, ProductEntity updatedProduct){
        ProductEntity product = getProductById(id);

        product.setName(updatedProduct.getName());
        product.setPrice(updatedProduct.getPrice());
        product.setAvailable(updatedProduct.getStock() >0);
        product.setStock(updatedProduct.getStock());
        product.setDescription(updatedProduct.getDescription());
        product.setCategory(updatedProduct.getCategory());
        product.setImageUrl(updatedProduct.getImageUrl());

       return productRepository.save(product);

    }
    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
    public List<ProductEntity> searchProducts(String name){
        return productRepository.findByNameContainingIgnoreCase(name);
    }


}
