package com.shoppingapp.repository;

import com.shoppingapp.model.Order;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository {

    private static List<Order> orders = new ArrayList<>();

    public static void addOrder(Order order) {
        orders.add(order);
    }

    public static List<Order> getAllOrders() {
        return orders;
    }

    public static Order getOrderById(int orderId) {
        for (Order o : orders) {
            if (o.getOrderId() == orderId) {
                return o;
            }
        }
        return null;
    }
}
