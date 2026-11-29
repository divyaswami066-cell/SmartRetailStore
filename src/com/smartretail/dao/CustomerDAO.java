package com.smartretail.dao;

import com.smartretail.model.Customer;
import com.smartretail.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {
    public void addCustomer(Customer customer) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO customers(customer_name,phone,email,address) VALUES(?,?,?,?)")) {
            statement.setString(1, customer.getCustomerName());
            statement.setString(2, customer.getPhone());
            statement.setString(3, customer.getEmail());
            statement.setString(4, customer.getAddress());
            statement.executeUpdate();
        }
    }

    public List<Customer> getAllCustomers() throws SQLException {
        List<Customer> customers = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM customers");
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                customers.add(new Customer(result.getInt("customer_id"), result.getString("customer_name"),
                        result.getString("phone"), result.getString("email"), result.getString("address")));
            }
        }
        return customers;
    }

    public Customer getCustomerById(int customerId) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT customer_id, customer_name, phone, email, address FROM customers WHERE customer_id=?")) {
            statement.setInt(1, customerId);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) return null;
                return new Customer(
                        result.getInt("customer_id"),
                        result.getString("customer_name"),
                        result.getString("phone"),
                        result.getString("email"),
                        result.getString("address"));
            }
        }
    }

    public void updateCustomer(Customer customer) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "UPDATE customers SET customer_name=?, phone=?, email=?, address=? WHERE customer_id=?")) {
            statement.setString(1, customer.getCustomerName());
            statement.setString(2, customer.getPhone());
            statement.setString(3, customer.getEmail());
            statement.setString(4, customer.getAddress());
            statement.setInt(5, customer.getCustomerId());
            statement.executeUpdate();
        }
    }

    public void deleteCustomer(int customerId) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "DELETE FROM customers WHERE customer_id=?")) {
            statement.setInt(1, customerId);
            statement.executeUpdate();
        }
    }
}
