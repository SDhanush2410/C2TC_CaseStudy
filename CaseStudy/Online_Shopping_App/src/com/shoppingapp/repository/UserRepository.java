package com.shoppingapp.repository;

import com.shoppingapp.model.Admin;
import com.shoppingapp.model.Customer;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private static List<Admin> admins = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();

    public static void addAdmin(Admin admin) {
        admins.add(admin);
    }

    public static void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public static List<Admin> getAllAdmins() {
        return admins;
    }

    public static List<Customer> getAllCustomers() {
        return customers;
    }

    public static Customer getCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getUserId() == id) {
                return c;
            }
        }
        return null;
    }
}
