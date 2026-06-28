package com.gustavo.baozistore.repository;

import com.gustavo.baozistore.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
