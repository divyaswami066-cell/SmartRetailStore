package com.smartretail.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/retail_store";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "MySQL123";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException exception) {
            throw new SQLException("MySQL JDBC Driver not found", exception);
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
