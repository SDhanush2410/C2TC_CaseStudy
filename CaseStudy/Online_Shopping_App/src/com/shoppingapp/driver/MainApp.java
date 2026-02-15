package com.shoppingapp.driver;

import com.shoppingapp.model.*;
import com.shoppingapp.service.*;
import com.shoppingapp.serviceimpl.*;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    private static final Scanner sc = new Scanner(System.in);

    private static final ProductService productService = new ProductServiceImpl();
    private static final AdminService adminService = new AdminServiceImpl();
    private static final CustomerService customerService = new CustomerServiceImpl(productService);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> adminMenu();
                case 2 -> customerMenu();
                case 3 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ---------------- ADMIN MENU ----------------

    private static void adminMenu() {
        while (true) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. View Products");
            System.out.println("4. Create Admin");
            System.out.println("5. View Admins");
            System.out.println("6. Update Order Status");
            System.out.println("7. View Orders");
            System.out.println("8. Return");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> removeProduct();
                case 3 -> viewProducts();
                case 4 -> createAdmin();
                case 5 -> viewAdmins();
                case 6 -> updateOrderStatus();
                case 7 -> viewAllOrders();
                case 8 -> {
                    System.out.println("Exiting Admin...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int qty = sc.nextInt();

        productService.addProduct(new Product(id, name, price, qty));
        System.out.println("Product added successfully!");
    }

    private static void removeProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        productService.removeProduct(id);
        System.out.println("Product removed successfully!");
    }

    private static void viewProducts() {
        System.out.println("\nProducts:");
        for (Product p : productService.viewProducts()) {
            System.out.println(p);
        }
    }

    private static void createAdmin() {
        System.out.print("Enter Admin ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Username: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        adminService.createAdmin(new Admin(id, name, email));
        System.out.println("Admin created successfully!");
    }

    private static void viewAdmins() {
        System.out.println("\nAdmins:");
        for (Admin a : adminService.viewAdmins()) {
            System.out.println(a);
        }
    }

    private static void updateOrderStatus() {
        System.out.print("Enter Order ID: ");
        int orderId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new status (Completed/Delivered/Cancelled): ");
        String status = sc.nextLine();

        adminService.updateOrderStatus(orderId, status);
    }

    private static void viewAllOrders() {
        System.out.println("\nOrders:");
        for (Order o : adminService.viewAllOrders()) {
            System.out.println("Order ID: " + o.getOrderId() +
                    ", Customer: " + o.getCustomer().getUsername() +
                    ", Status: " + o.getStatus());
            for (ProductQuantityPair pqp : o.getProducts()) {
                System.out.println("  Product: " +
                        pqp.getProduct().getName() +
                        ", Quantity: " + pqp.getQuantity());
            }
        }
    }

    // ---------------- CUSTOMER MENU ----------------

    private static void customerMenu() {
        while (true) {
            System.out.println("\nCustomer Menu:");
            System.out.println("1. Create Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Place Order");
            System.out.println("4. View Orders");
            System.out.println("5. View Products");
            System.out.println("6. Return");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> createCustomer();
                case 2 -> viewCustomers();
                case 3 -> placeOrder();
                case 4 -> viewCustomerOrders();
                case 5 -> viewProducts();
                case 6 -> {
                    System.out.println("Exiting Customer Menu...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void createCustomer() {
        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Username: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        customerService.createCustomer(new Customer(id, name, email, address));
        System.out.println("Customer created successfully!");
    }

    private static void viewCustomers() {
        System.out.println("\nCustomers:");
        for (Customer c : customerService.viewCustomers()) {
            System.out.println(c);
        }
    }

    private static void placeOrder() {
        System.out.print("Enter Customer ID: ");
        int customerId = sc.nextInt();

        Customer customer = customerService.viewCustomers()
                .stream()
                .filter(c -> c.getUserId() == customerId)
                .findFirst()
                .orElse(null);

        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        while (true) {
            System.out.print("Enter Product ID to add to order (or -1 to complete): ");
            int productId = sc.nextInt();
            if (productId == -1) break;

            Product product = productService.getProductById(productId);
            if (product == null) {
                System.out.println("Invalid product!");
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            customer.getShoppingCart().addItem(product, qty);
        }

        customerService.placeOrder(customerId);
        System.out.println("\nOrder placed successfully!");
    }

    private static void viewCustomerOrders() {
        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();

        List<Order> orders = customerService.viewOrdersByCustomer(id);
        System.out.println("\nOrders:");
        for (Order o : orders) {
            System.out.println("Order ID: " + o.getOrderId() +
                    ", Status: " + o.getStatus());
            for (ProductQuantityPair pqp : o.getProducts()) {
                System.out.println("  Product: " +
                        pqp.getProduct().getName() +
                        ", Quantity: " + pqp.getQuantity());
            }
        }
    }
}
