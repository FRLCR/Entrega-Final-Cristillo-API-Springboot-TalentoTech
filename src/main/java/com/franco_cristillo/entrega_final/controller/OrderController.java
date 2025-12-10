package com.franco_cristillo.entrega_final.controller;

import com.franco_cristillo.entrega_final.dto.OrderRequest;
import com.franco_cristillo.entrega_final.entity.CustomerOrder;
import com.franco_cristillo.entrega_final.repository.OrderRepository;
import com.franco_cristillo.entrega_final.service.OrderServiceJPA;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class OrderController {

    private OrderServiceJPA service;

    public OrderController(OrderServiceJPA service){
        this.service = service;
    }

    @PostMapping("/order")
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest request) {
        CustomerOrder order = service.createOrder(request.getProductsId(), request.getQuantities());
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @GetMapping("/orders")
    public ResponseEntity<?> getOrders(){

        List<CustomerOrder> orderList = this.service.getCustomerOrders();
        return ResponseEntity.status(HttpStatus.OK).body(orderList);
    }
}
