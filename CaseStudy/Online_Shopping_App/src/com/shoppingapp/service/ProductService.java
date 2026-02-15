package com.shoppingapp.service;

import com.shoppingapp.model.Product;
import java.util.List;

public interface ProductService {

    void addProduct(Product product);

    void removeProduct(int productId);

    List<Product> viewProducts();

    Product getProductById(int productId);
}
