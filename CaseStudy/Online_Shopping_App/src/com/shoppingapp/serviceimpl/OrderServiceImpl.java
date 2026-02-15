package com.shoppingapp.serviceimpl;

import com.shoppingapp.model.Order;
import com.shoppingapp.repository.OrderRepository;
import com.shoppingapp.service.OrderService;
import java.util.List;

public class OrderServiceImpl implements OrderService {

    @Override
    public Order createOrder(Order order) {
        OrderRepository.addOrder(order);
        return order;
    }

    @Override
    public List<Order> getAllOrders() {
        return OrderRepository.getAllOrders();
    }

    @Override
    public Order getOrderById(int orderId) {
        return OrderRepository.getOrderById(orderId);
    }
}
