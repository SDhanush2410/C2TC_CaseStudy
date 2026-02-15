package com.shoppingapp.model;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {

    private Customer customer;
    private Map<Product, Integer> items;

    public ShoppingCart(Customer customer) {
        this.customer = customer;
        this.items = new HashMap<>();
    }

    public void addItem(Product product, int quantity) {
        items.put(product, items.getOrDefault(product, 0) + quantity);
    }

    public Map<Product, Integer> getItems() {
        return items;
    }

    public void clearCart() {
        items.clear();
    }
}
