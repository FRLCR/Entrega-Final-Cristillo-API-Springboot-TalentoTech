package com.franco_cristillo.entrega_final.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
public class CustomerOrder {

    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    private Double price;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items = new ArrayList<>();

    public CustomerOrder(){}
    public CustomerOrder(List<Product> productsId, List<Integer> quantity, Double price){
        this.items = setItems(productsId, quantity);
        this.price = price;
    }

    private List<OrderItem> setItems(List<Product> products, List<Integer> quantities) {

        if (products.size() != quantities.size()) {
            throw new IllegalArgumentException("La cantidad de productos no coincide con las cantidades.");
        }

        List<OrderItem> items = new ArrayList<>();

        for (int i = 0; i < products.size(); i++) {
            OrderItem item = new OrderItem(
                    this,                 // CustomerOrder
                    products.get(i),      // Product
                    quantities.get(i)     // Cantidad
            );

            items.add(item);
        }
        return items;
    }

}