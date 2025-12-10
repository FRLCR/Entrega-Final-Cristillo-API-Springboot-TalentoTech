package com.franco_cristillo.entrega_final.service;

import com.franco_cristillo.entrega_final.entity.CustomerOrder;

import java.util.List;

public interface OrderService {

    CustomerOrder createOrder(List<Long> productsId, List<Integer> quantities);
    List<CustomerOrder> getCustomerOrders();
}
