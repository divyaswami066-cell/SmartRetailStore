package com.smartretail.model;

import java.time.LocalDate;

public class StockHistory {
    private int historyId;
    private int productId;
    private String changeType;
    private int quantity;
    private LocalDate changeDate;

    public StockHistory(int historyId, int productId, String changeType,
                        int quantity, LocalDate changeDate) {
        this.historyId = historyId;
        this.productId = productId;
        this.changeType = changeType;
        this.quantity = quantity;
        this.changeDate = changeDate;
    }

    public int getHistoryId() { return historyId; }
    public int getProductId() { return productId; }
    public String getChangeType() { return changeType; }
    public int getQuantity() { return quantity; }
    public LocalDate getChangeDate() { return changeDate; }

    @Override
    public String toString() {
        return historyId + " | Product " + productId + " | " + changeType
                + " | Quantity " + quantity + " | " + changeDate;
    }
}
