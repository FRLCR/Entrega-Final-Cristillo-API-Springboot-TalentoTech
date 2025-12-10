package com.franco_cristillo.entrega_final.service;

import com.franco_cristillo.entrega_final.entity.Product;

import java.util.List;

public interface ProductService {

    Product saveProduct(Product product);
    List<Product> getProductList(String name, Float price, Boolean oos);
    Product getProduct(Long id);
    Product deleteProduct(Long id);
    Product updateProduct(Long id, Product dataProduct);

    void updateStock(Long id, Integer quantity);
}
