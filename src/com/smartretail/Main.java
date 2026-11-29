package com.smartretail;

import com.smartretail.model.Customer;
import com.smartretail.model.Product;
import com.smartretail.model.SaleItem;
import com.smartretail.model.StockHistory;
import com.smartretail.service.RetailService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final RetailService service = new RetailService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = readInt("Choose option: ");
            try {
                switch (choice) {
                    case 1: manageProducts(); break;
                    case 2: manageCustomers(); break;
                    case 3: createSale(); break;
                    case 4: showLowStock(); break;
                    case 5: showStockHistory(); break;
                    case 0:
                        System.out.println("Thank you. Exiting Smart Retail Store.");
                        return;
                    default: System.out.println("Invalid option.");
                }
            } catch (SQLException | NumberFormatException exception) {
                System.out.println("Database error: " + exception.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== SMART RETAIL STORE =====");
        System.out.println("1. Manage Products");
        System.out.println("2. Manage Customers");
        System.out.println("3. Create Sale");
        System.out.println("4. View Low Stock");
        System.out.println("5. View Stock History");
        System.out.println("0. Exit");
    }

    private static void manageProducts() throws SQLException {
        System.out.println("1. Add  2. View  3. Update  4. Delete");
        int choice = readInt("Choice: ");
        if (choice == 1) {
            service.addProduct(new Product(0, readLine("Product name: "),
                    readLine("Category: "), readDouble("Price: "),
                    readInt("Stock quantity: "), readInt("Reorder level: ")));
            System.out.println("Product added.");
        } else if (choice == 2) {
            for (Product product : service.getAllProducts()) System.out.println(product);
        } else if (choice == 3) {
            int id = readInt("Product ID: ");
            Product product = service.getProductById(id);
            if (product == null) {
                System.out.println("Product not found.");
                return;
            }
            product.setProductName(readLine("Name [" + product.getProductName() + "]: "));
            product.setCategory(readLine("Category [" + product.getCategory() + "]: "));
            product.setPrice(readDouble("Price [" + product.getPrice() + "]: "));
            product.setStockQuantity(readInt("Stock [" + product.getStockQuantity() + "]: "));
            product.setReorderLevel(readInt("Reorder [" + product.getReorderLevel() + "]: "));
            service.updateProduct(product);
            System.out.println("Product updated.");
        } else if (choice == 4) {
            service.deleteProduct(readInt("Product ID: "));
            System.out.println("Product deleted.");
        }
    }

    private static void manageCustomers() throws SQLException {
        System.out.println("1. Add  2. View  3. Update  4. Delete");
        int choice = readInt("Choice: ");
        if (choice == 1) {
            service.addCustomer(new Customer(0, readLine("Name: "), readLine("Phone: "),
                    readLine("Email: "), readLine("Address: ")));
            System.out.println("Customer added.");
        } else if (choice == 2) {
            for (Customer customer : service.getAllCustomers()) System.out.println(customer);
        } else if (choice == 3) {
            int id = readInt("Customer ID: ");
            Customer customer = service.getCustomerById(id);
            if (customer == null) {
                System.out.println("Customer not found.");
                return;
            }
            customer.setCustomerName(readLine("Name [" + customer.getCustomerName() + "]: "));
            customer.setPhone(readLine("Phone [" + customer.getPhone() + "]: "));
            customer.setEmail(readLine("Email [" + customer.getEmail() + "]: "));
            customer.setAddress(readLine("Address [" + customer.getAddress() + "]: "));
            service.updateCustomer(customer);
            System.out.println("Customer updated.");
        } else if (choice == 4) {
            service.deleteCustomer(readInt("Customer ID: "));
            System.out.println("Customer deleted.");
        }
    }

    private static void createSale() throws SQLException {
        List<SaleItem> items = new ArrayList<>();
        for (Product product : service.getAllProducts()) System.out.println(product);
        while (true) {
            int productId = readInt("Product ID (0 to finish): ");
            if (productId == 0) break;
            int quantity = readInt("Quantity: ");
            if (service.getProductById(productId) == null) {
                System.out.println("Product not found.");
            } else {
                items.add(new SaleItem(productId, quantity, 0.0));
            }
        }
        if (items.isEmpty()) {
            System.out.println("Sale cancelled: no items.");
            return;
        }
        Integer customerId = readOptionalInt("Customer ID (blank for walk-in): ");
        int saleId = service.createSale(customerId, items);
        System.out.println("Sale created successfully. Sale ID: " + saleId);
    }

    private static void showLowStock() throws SQLException {
        List<Product> lowStock = service.getLowStockProducts();
        if (lowStock.isEmpty()) System.out.println("No low-stock products.");
        else for (Product product : lowStock) System.out.println(product);
    }

    private static void showStockHistory() throws SQLException {
        for (StockHistory entry : service.getAllStockHistory()) System.out.println(entry);
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static Integer readOptionalInt(String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? null : Integer.valueOf(value);
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
