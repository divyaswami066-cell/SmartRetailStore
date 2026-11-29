package com.smartretail.dao;

import com.smartretail.model.SaleItem;
import com.smartretail.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.List;

public class SalesDAO {
    public int createSale(Integer customerId, List<SaleItem> items) throws SQLException {
        Connection connection = null;
        try {
            connection = DBConnection.getConnection();
            connection.setAutoCommit(false);

            double total = 0.0;
            for (SaleItem item : items) {
                try (PreparedStatement statement = connection.prepareStatement(
                        "SELECT price, stock_quantity FROM products WHERE product_id=? FOR UPDATE")) {
                    statement.setInt(1, item.getProductId());
                    try (ResultSet result = statement.executeQuery()) {
                        if (!result.next()) {
                            throw new SQLException("Product not found: " + item.getProductId());
                        }
                        if (result.getInt("stock_quantity") < item.getQuantity()) {
                            throw new SQLException("Insufficient stock for product ID " + item.getProductId());
                        }
                        total += result.getDouble("price") * item.getQuantity();
                    }
                }
            }

            int saleId;
            try (PreparedStatement statement = connection.prepareStatement(
                    "INSERT INTO sales(customer_id, total_amount) VALUES (?, ?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                if (customerId == null) statement.setNull(1, Types.INTEGER);
                else statement.setInt(1, customerId);
                statement.setDouble(2, total);
                statement.executeUpdate();
                try (ResultSet keys = statement.getGeneratedKeys()) {
                    if (!keys.next()) throw new SQLException("Could not create sale");
                    saleId = keys.getInt(1);
                }
            }

            for (SaleItem item : items) {
                double price = getProductPrice(connection, item.getProductId());
                try (PreparedStatement itemStatement = connection.prepareStatement(
                        "INSERT INTO sale_items(sale_id, product_id, quantity, unit_price) VALUES (?, ?, ?, ?)");
                     PreparedStatement stockStatement = connection.prepareStatement(
                        "UPDATE products SET stock_quantity=stock_quantity-? WHERE product_id=?");
                     PreparedStatement historyStatement = connection.prepareStatement(
                        "INSERT INTO stock_history(product_id, change_type, quantity, change_date) VALUES (?, 'SALE', ?, ?)")) {
                    itemStatement.setInt(1, saleId);
                    itemStatement.setInt(2, item.getProductId());
                    itemStatement.setInt(3, item.getQuantity());
                    itemStatement.setDouble(4, price);
                    itemStatement.executeUpdate();

                    stockStatement.setInt(1, item.getQuantity());
                    stockStatement.setInt(2, item.getProductId());
                    stockStatement.executeUpdate();

                    historyStatement.setInt(1, item.getProductId());
                    historyStatement.setInt(2, item.getQuantity());
                    historyStatement.setDate(3, Date.valueOf(LocalDate.now()));
                    historyStatement.executeUpdate();
                }
            }

            connection.commit();
            return saleId;
        } catch (SQLException exception) {
            if (connection != null) connection.rollback();
            throw exception;
        } finally {
            if (connection != null) connection.close();
        }
    }

    private double getProductPrice(Connection connection, int productId) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT price FROM products WHERE product_id=?")) {
            statement.setInt(1, productId);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) throw new SQLException("Product not found");
                return result.getDouble("price");
            }
        }
    }
}
