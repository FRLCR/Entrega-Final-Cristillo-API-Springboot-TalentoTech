package com.franco_cristillo.entrega_final.repository;

import com.franco_cristillo.entrega_final.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository {

    CustomerOrder createOrder(CustomerOrder order);
    List<CustomerOrder> getCustomOrders();

}
