package com.franco_cristillo.entrega_final.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.io.Serializable;
import java.util.Objects;
@Getter
@Entity
@Table(name = "order_item")
public class OrderItem {

    @EmbeddedId
    private OrderItemKey id;

    @MapsId("orderId")
    @ManyToOne
    @JoinColumn(name = "order_id")
    private CustomerOrder order;

    @MapsId("productId")
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private Integer quantity;

    public OrderItem() {}

    public OrderItem(CustomerOrder order, Product product, Integer quantity) {
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.id = new OrderItemKey(order.getId(), product.getId());
    }

    public void setId(OrderItemKey id) { this.id = id; }
    public void setOrder(CustomerOrder order) { this.order = order; }
    public void setProduct(Product product) { this.product = product; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    @Embeddable
    public static class OrderItemKey implements Serializable {
        private Long orderId;
        private Long productId;

        public OrderItemKey() {}
        public OrderItemKey(Long orderId, Long productId) {
            this.orderId = orderId;
            this.productId = productId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof OrderItemKey)) return false;
            OrderItemKey that = (OrderItemKey) o;
            return Objects.equals(orderId, that.orderId) &&
                    Objects.equals(productId, that.productId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(orderId, productId);
        }
    }
}