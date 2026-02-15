package com.shoppingapp.service;

import com.shoppingapp.model.Customer;
import com.shoppingapp.model.Order;
import java.util.List;

public interface CustomerService {

    void createCustomer(Customer customer);

    List<Customer> viewCustomers();

    void placeOrder(int customerId);

    List<Order> viewOrdersByCustomer(int customerId);
}
