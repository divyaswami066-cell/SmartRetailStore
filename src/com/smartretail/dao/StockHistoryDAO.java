package com.smartretail.dao;

import com.smartretail.model.StockHistory;
import com.smartretail.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StockHistoryDAO {
    public void addStockHistory(int productId, String changeType, int quantity) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO stock_history(product_id, change_type, quantity, change_date) VALUES (?, ?, ?, CURDATE())")) {
            statement.setInt(1, productId);
            statement.setString(2, changeType);
            statement.setInt(3, quantity);
            statement.executeUpdate();
        }
    }

    public List<StockHistory> getAllStockHistory() throws SQLException {
        List<StockHistory> history = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT history_id, product_id, change_type, quantity, change_date FROM stock_history ORDER BY history_id");
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                Date date = result.getDate("change_date");
                history.add(new StockHistory(
                        result.getInt("history_id"),
                        result.getInt("product_id"),
                        result.getString("change_type"),
                        result.getInt("quantity"),
                        date == null ? null : date.toLocalDate()));
            }
        }
        return history;
    }

    public List<StockHistory> getStockHistoryByProduct(int productId) throws SQLException {
        List<StockHistory> history = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT history_id, product_id, change_type, quantity, change_date FROM stock_history WHERE product_id=? ORDER BY history_id")) {
            statement.setInt(1, productId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    Date date = result.getDate("change_date");
                    history.add(new StockHistory(
                            result.getInt("history_id"),
                            result.getInt("product_id"),
                            result.getString("change_type"),
                            result.getInt("quantity"),
                            date == null ? null : date.toLocalDate()));
                }
            }
        }
        return history;
    }
}
