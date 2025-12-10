package com.franco_cristillo.entrega_final.service;

import com.franco_cristillo.entrega_final.entity.CustomerOrder;
import com.franco_cristillo.entrega_final.entity.Product;
import com.franco_cristillo.entrega_final.repository.OrderRepository;
import com.franco_cristillo.entrega_final.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceJPA implements OrderService{

    private final OrderRepository repository;
    private final ProductService productService;

    public OrderServiceJPA(OrderRepository repository, ProductService productService){
        this.repository = repository; this.productService = productService;
    }

    @Override
    public CustomerOrder createOrder(List<Long> productsId, List<Integer> quantities) {

        CustomerOrder newOrder = null;
        if (productsId.isEmpty() || quantities.isEmpty() || productsId.size() != quantities.size()) {
            throw new IllegalArgumentException("No coinciden las cantidades");
        } else {
            boolean isPossible = true;
            int i = 0;
            Double[] prices = new Double[quantities.size()];
            Double totalPrice = (double) 0;
            List<Product> productList = new ArrayList<>();
            while (i < productsId.size() && isPossible){
                Product product = this.productService.getProduct(productsId.get(i));
                int quantity = quantities.get(i);
                isPossible = this.checkStock(product, quantity);

                if (isPossible){
                    productList.add(product);
                    totalPrice += product.getPrice() * quantity;
                }
                i++;
            }

            if (isPossible){
                newOrder = this.repository.createOrder(new CustomerOrder(productList, quantities, totalPrice));
                this.updateStock(productsId, quantities);
            } else {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se ha podido generar la orden. Algun producto no cuenta con stock suficiente");
            }
        }
        return newOrder;
    }

    @Override
    public List<CustomerOrder> getCustomerOrders() {
        return this.repository.getCustomOrders();
    }

    private boolean checkStock(Product product, int quantity){
        boolean isPossible = (quantity > 0 && product.hasStock(quantity));
        return isPossible;
    }

    private void updateStock(List<Long> productsId, List<Integer> quantities){
        int i = 0;
        for (Long id : productsId){
            this.productService.updateStock(id, quantities.get(i));
            i++;
        }
    }
}
