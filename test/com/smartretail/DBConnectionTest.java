package com.smartretail;

import com.smartretail.util.DBConnection;

import java.sql.Connection;
import java.sql.DatabaseMetaData;

public class DBConnectionTest {
    public static void main(String[] args) {
        try (Connection connection = DBConnection.getConnection()) {
            if (connection == null || connection.isClosed()) {
                throw new AssertionError("Database connection failed");
            }
            DatabaseMetaData metadata = connection.getMetaData();
            if (!"retail_store".equalsIgnoreCase(connection.getCatalog())) {
                throw new AssertionError("Expected database retail_store");
            }
            System.out.println("PASS: connected to " + connection.getCatalog());
            System.out.println("PASS: JDBC " + metadata.getDriverName());
        } catch (Exception exception) {
            System.err.println("FAIL: " + exception.getMessage());
            System.exit(1);
        }
    }
}
