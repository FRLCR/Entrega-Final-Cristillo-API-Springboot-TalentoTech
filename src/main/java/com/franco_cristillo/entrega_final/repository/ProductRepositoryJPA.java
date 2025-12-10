package com.franco_cristillo.entrega_final.repository;

import com.franco_cristillo.entrega_final.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepositoryJPA extends JpaRepository<Product, Long> {


    List<Product> findByNameContainingIgnoreCase(String nombre);

    List<Product> findByPriceLessThanEqual(Float precio);

    List<Product> findByNameContainingIgnoreCaseAndPriceLessThanEqual(String nombre, Float precio);

    List<Product> findByStockLessThan(Integer stock);
}