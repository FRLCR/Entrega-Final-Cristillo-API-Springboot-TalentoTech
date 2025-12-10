package com.franco_cristillo.entrega_final.dto;

import java.util.List;

public class OrderRequest {
    private List<Long> productsId;
    private List<Integer> quantities;

    public List<Integer> getQuantities() {
        return quantities;
    }

    public void setQuantities(List<Integer> quantities) {
        this.quantities = quantities;
    }

    public List<Long> getProductsId() {
        return productsId;
    }

    public void setProductsId(List<Long> productsId) {
        this.productsId = productsId;
    }
}