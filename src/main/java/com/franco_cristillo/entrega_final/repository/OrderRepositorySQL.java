package com.franco_cristillo.entrega_final.repository;

import com.franco_cristillo.entrega_final.entity.CustomerOrder;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderRepositorySQL implements OrderRepository{

    private final OrderRepositoryJPA repository;

    public OrderRepositorySQL(OrderRepositoryJPA repository){
        this.repository = repository;
    }

    @Override
    public CustomerOrder createOrder(CustomerOrder order) {

        return this.repository.save(order);
    }

    @Override
    public List<CustomerOrder> getCustomOrders() {
        return this.repository.findAll();
    }
}
