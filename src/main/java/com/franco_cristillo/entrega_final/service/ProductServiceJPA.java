package com.franco_cristillo.entrega_final.service;

import com.franco_cristillo.entrega_final.entity.Product;
import com.franco_cristillo.entrega_final.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceJPA implements ProductService {

    private ProductRepository repository;

    public ProductServiceJPA(ProductRepository repository){
        this.repository = repository;
    }

    @Override
    public Product saveProduct(Product product) {
    //    product.setName(product.getName().toUpperCase());
        return this.repository.saveProduct(product);
    }

    @Override
    public List<Product> getProductList(String name, Float price, Boolean oos) {
        List<Product> productList = new ArrayList<>();
        boolean searchByName = !name.isBlank();
        boolean searchByPrice = price > 0;

        productList = oos ? this.repository.getProductsOutOfStock() : null;

        if (searchByName && searchByPrice){
            productList = this.repository.getProductsByNameAndPrice(name, price);
        } else if(searchByName){
            productList = this.repository.getProductsByName(name);
        } else if(searchByPrice){
            productList = this.repository.getProductsByPrice(price);
        } else if (!oos){
            productList = this.repository.getProductList();
        }

        return productList;
    }


    @Override
    public Product getProduct(Long id) {
        Product product = this.repository.getProductById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
        return product;
    }

    @Override
    public Product deleteProduct(Long id) {
        Product deletedProduct = null;
        Optional<Product> product = this.repository.getProductById(id);

        if (product.isPresent()){
            deletedProduct = product.get();
            this.repository.deleteProduct(deletedProduct);
        }

        return deletedProduct;
    }

    @Override
    public Product updateProduct(Long id, Product dataProduct) {
        Product product = this.repository.getProductById(id).orElseThrow(() ->  new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));

        product.update(dataProduct);
        this.repository.saveProduct(product);
        return product;
    }

    @Override
    public void updateStock(Long id, Integer quantity) {
        Product product = this.getProduct(id);
        product.restarStock(quantity);
        this.updateProduct(id, product);
    }
}
