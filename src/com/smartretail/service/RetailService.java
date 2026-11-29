package com.smartretail.service;

import com.smartretail.dao.*;
import com.smartretail.model.*;

import java.sql.SQLException;
import java.util.List;

public class RetailService {
    private final ProductDAO productDAO = new ProductDAO();
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final SalesDAO salesDAO = new SalesDAO();
    private final StockHistoryDAO stockHistoryDAO = new StockHistoryDAO();

    public void addProduct(Product product) throws SQLException { productDAO.addProduct(product); }
    public List<Product> getAllProducts() throws SQLException { return productDAO.getAllProducts(); }
    public Product getProductById(int id) throws SQLException { return productDAO.getProductById(id); }
    public void updateProduct(Product product) throws SQLException { productDAO.updateProduct(product); }
    public void deleteProduct(int id) throws SQLException { productDAO.deleteProduct(id); }
    public List<Product> getLowStockProducts() throws SQLException { return productDAO.getLowStockProducts(); }

    public void addCustomer(Customer customer) throws SQLException { customerDAO.addCustomer(customer); }
    public List<Customer> getAllCustomers() throws SQLException { return customerDAO.getAllCustomers(); }
    public Customer getCustomerById(int id) throws SQLException { return customerDAO.getCustomerById(id); }
    public void updateCustomer(Customer customer) throws SQLException { customerDAO.updateCustomer(customer); }
    public void deleteCustomer(int id) throws SQLException { customerDAO.deleteCustomer(id); }

    public int createSale(Integer customerId, List<SaleItem> items) throws SQLException {
        return salesDAO.createSale(customerId, items);
    }

    public void addStockHistory(int productId, String changeType, int quantity) throws SQLException {
        stockHistoryDAO.addStockHistory(productId, changeType, quantity);
    }
    public List<StockHistory> getAllStockHistory() throws SQLException {
        return stockHistoryDAO.getAllStockHistory();
    }
    public List<StockHistory> getStockHistoryByProduct(int productId) throws SQLException {
        return stockHistoryDAO.getStockHistoryByProduct(productId);
    }
}
