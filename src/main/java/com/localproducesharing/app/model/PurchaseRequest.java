package com.localproducesharing.app.model;

import jakarta.validation.constraints.Min;

public class PurchaseRequest {

    @Min(1)
    private double quantity;

    public  double getQuantity() {
        return quantity;
    }
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }
}
