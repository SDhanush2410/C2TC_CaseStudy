package com.shoppingapp.serviceimpl;

import com.shoppingapp.model.Product;
import com.shoppingapp.repository.ProductRepository;
import com.shoppingapp.service.ProductService;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    @Override
    public void addProduct(Product product) {
        ProductRepository.addProduct(product);
    }

    @Override
    public void removeProduct(int productId) {
        ProductRepository.removeProduct(productId);
    }

    @Override
    public List<Product> viewProducts() {
        return ProductRepository.getAllProducts();
    }

    @Override
    public Product getProductById(int productId) {
        return ProductRepository.getProductById(productId);
    }
}
