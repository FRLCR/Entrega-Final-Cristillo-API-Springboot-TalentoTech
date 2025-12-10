package com.franco_cristillo.entrega_final.repository;

import com.franco_cristillo.entrega_final.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepositorySQL implements ProductRepository{

    private ProductRepositoryJPA repository;

    public ProductRepositorySQL(ProductRepositoryJPA repository){
        this.repository = repository;
    }

    @Override
    public Product saveProduct(Product producto) {
        return this.repository.save(producto);
    }

    @Override
    public void deleteProduct(Product producto) {

    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return this.repository.findById(id);
    }

    @Override
    public List<Product> getProductList() {
        return this.repository.findAll();
    }

    @Override
    public List<Product> getProductsByName(String nombre) {
        return this.repository.findByNameContainingIgnoreCase(nombre);
    }

    @Override
    public List<Product> getProductsByPrice(Float precio) {
        return this.repository.findByPriceLessThanEqual(precio);
    }

    @Override
    public List<Product> getProductsByNameAndPrice(String nombre, Float precio) {
        return this.repository.findByNameContainingIgnoreCaseAndPriceLessThanEqual(nombre, precio);
    }


    @Override
    public List<Product> getProductsOutOfStock() {
        return this.repository.findByStockLessThan(1);
    }

}
