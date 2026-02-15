package com.shoppingapp.repository;

import com.shoppingapp.model.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    private static List<Product> products = new ArrayList<>();

    public static void addProduct(Product product) {
        products.add(product);
    }

    public static void removeProduct(int productId) {
        products.removeIf(p -> p.getProductId() == productId);
    }

    public static List<Product> getAllProducts() {
        return products;
    }

    public static Product getProductById(int productId) {
        for (Product p : products) {
            if (p.getProductId() == productId) {
                return p;
            }
        }
        return null;
    }
}
