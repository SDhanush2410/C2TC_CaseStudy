package com.shoppingapp.serviceimpl;

import com.shoppingapp.model.*;
import com.shoppingapp.repository.OrderRepository;
import com.shoppingapp.repository.UserRepository;
import com.shoppingapp.service.CustomerService;
import com.shoppingapp.service.ProductService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CustomerServiceImpl implements CustomerService {

    private ProductService productService;

    public CustomerServiceImpl(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public void createCustomer(Customer customer) {
        UserRepository.addCustomer(customer);
    }

    @Override
    public List<Customer> viewCustomers() {
        return UserRepository.getAllCustomers();
    }

    @Override
    public void placeOrder(int customerId) {
        Customer customer = UserRepository.getCustomerById(customerId);
        if (customer == null) return;

        ShoppingCart cart = customer.getShoppingCart();
        List<ProductQuantityPair> orderItems = new ArrayList<>();

        for (Map.Entry<Product, Integer> entry : cart.getItems().entrySet()) {
            Product product = entry.getKey();
            int qty = entry.getValue();

            product.reduceStock(qty);
            orderItems.add(new ProductQuantityPair(product, qty));
        }

        Order order = new Order(OrderRepository.getAllOrders().size() + 1, customer, orderItems);
        OrderRepository.addOrder(order);
        customer.getOrders().add(order);
        cart.clearCart();
    }

    @Override
    public List<Order> viewOrdersByCustomer(int customerId) {
        Customer customer = UserRepository.getCustomerById(customerId);
        if (customer != null) {
            return customer.getOrders();
        }
        return new ArrayList<>();
    }
}
