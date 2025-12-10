package com.franco_cristillo.entrega_final.repository;

import com.franco_cristillo.entrega_final.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepositoryJPA  extends JpaRepository<CustomerOrder, Long> {
}
