package com.shoppingapp.service;

import com.shoppingapp.model.Admin;
import com.shoppingapp.model.Order;
import java.util.List;

public interface AdminService {

    void createAdmin(Admin admin);

    List<Admin> viewAdmins();

    void updateOrderStatus(int orderId, String status);

    List<Order> viewAllOrders();
}
