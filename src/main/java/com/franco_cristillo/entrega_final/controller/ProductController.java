package com.franco_cristillo.entrega_final.controller;

import com.franco_cristillo.entrega_final.entity.Product;
import com.franco_cristillo.entrega_final.service.ProductServiceJPA;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class ProductController {

    private ProductServiceJPA service;

    public ProductController(ProductServiceJPA service){
        this.service = service;
    }

    @PostMapping("/products")
    public ResponseEntity<?> createProduct(@RequestBody Product producto) {
            // Llamada al servicio para guardar el producto
            Product saved = this.service.saveProduct(producto);
            // Retornar el producto guardado
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/products")
    public List<Product> getProducts(@RequestParam(required = false, defaultValue = "") String name,
                                     @RequestParam(required = false, defaultValue = "0") Float price,
                                     @RequestParam(required = false, defaultValue = "false") Boolean oos){

       return this.service.getProductList(name, price, oos);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody Product productData) {
            Product updatedProduct = this.service.updateProduct(id, productData);
            return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("product/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id){
        Product deletedProduct = this.service.deleteProduct(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedProduct);
    }
}
