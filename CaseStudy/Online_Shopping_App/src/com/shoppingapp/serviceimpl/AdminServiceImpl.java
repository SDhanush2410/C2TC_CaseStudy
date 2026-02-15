package com.shoppingapp.serviceimpl;

import com.shoppingapp.model.Admin;
import com.shoppingapp.model.Order;
import com.shoppingapp.repository.OrderRepository;
import com.shoppingapp.repository.UserRepository;
import com.shoppingapp.service.AdminService;
import java.util.List;

public class AdminServiceImpl implements AdminService {

    @Override
    public void createAdmin(Admin admin) {
        UserRepository.addAdmin(admin);
    }

    @Override
    public List<Admin> viewAdmins() {
        return UserRepository.getAllAdmins();
    }

    @Override
    public void updateOrderStatus(int orderId, String status) {
        Order order = OrderRepository.getOrderById(orderId);
        if (order != null) {
            order.setStatus(status);
        }
    }

    @Override
    public List<Order> viewAllOrders() {
        return OrderRepository.getAllOrders();
    }
}
