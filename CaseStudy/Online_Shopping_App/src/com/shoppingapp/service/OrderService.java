package com.shoppingapp.service;

import com.shoppingapp.model.Order;
import java.util.List;

public interface OrderService {

    Order createOrder(Order order);

    List<Order> getAllOrders();

    Order getOrderById(int orderId);
}
