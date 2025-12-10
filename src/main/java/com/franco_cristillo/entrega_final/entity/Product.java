package com.franco_cristillo.entrega_final.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Entity
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Float price;
    private Integer stock;

    public Product(){}

    public Product(String name, String description, Float price, Integer stock){
        this.setName(name);
        this.setDescription(description);
        this.setPrice(price);
        this.setStock(stock);
    }
    public void update(Product productData) {
        this.setName(productData.getName());
        this.setStock(productData.getStock());
        this.setDescription(productData.getDescription());
        this.setPrice(productData.getPrice());
    }


    public void setName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.name = name;
    }
    public void setPrice(Float price){
        if (price == null || price < 0) {
            throw new IllegalArgumentException("El stock debe ser mayor o igual a 0");
        }
        this.price = price;
    }
    public void setStock(Integer stock) {
            if (stock == null || stock < 0) {
                throw new IllegalArgumentException("El stock debe ser mayor o igual a 0");
            }
            this.stock = stock;
    }

    public boolean hasStock(Integer stock){
        return this.stock >= stock;
    }

    public void restarStock(Integer quantity){
        this.stock -= hasStock(quantity) ? quantity : 0;
    }
}
