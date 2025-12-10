package com.franco_cristillo.entrega_final.repository;

import com.franco_cristillo.entrega_final.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository{

    Product saveProduct(Product producto);
    void deleteProduct(Product producto);
    Optional<Product> getProductById(Long id);
    List<Product> getProductList();
    List<Product> getProductsByName(String nombre);
    List<Product> getProductsByPrice(Float precio);
    List<Product> getProductsByNameAndPrice(String nombre, Float precio);
    List<Product> getProductsOutOfStock();
}