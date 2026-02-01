package com.localproducesharing.app.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ProduceRequest {

    @NotBlank
    private String produceType;

    @Min(1)
    private double quantity;

    @Min(1)
    private int pricePerUnit;

    private String description;

    public String getProduceType() {
        return produceType;
    }

    public void setProduceType(String produceType) {
        this.produceType = produceType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPricePerUnit() {
        return pricePerUnit;
    }

    public void setPricePerUnit(int pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }
}
