package com.impact.lessons.Repository;

import com.impact.lessons.Entity.ProductEntity;
import com.impact.lessons.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    List<ProductEntity> findByCategory(String category);

    List<ProductEntity> findByAvailableTrue();

    List<ProductEntity> findByPriceBetween(

            BigDecimal minPrice ,
            BigDecimal maxPrice
    );

    List<ProductEntity> findByNameIgnoringCase(String name);

    List<ProductEntity> findByNameContainingIgnoreCase(String name);
}
