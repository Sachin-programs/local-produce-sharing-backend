package com.localproducesharing.app.model;

public class ProduceResponse {

    private Long id;
    private String produceType;
    private double quantity;
    private int pricePerUnit;
    private String sellerName;

    public ProduceResponse(Long id, String produceType,double quantity, int pricePerUnit,String sellerName) {
        this.id = id;
        this.produceType = produceType;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.sellerName = sellerName;
    }

    public Long getId() {
        return id;
    }

    public String getProduceType() {
        return produceType;
    }

    public double getQuantity() {
        return quantity;
    }

    public int getPricePerUnit() {
        return pricePerUnit;
    }

    public String getSellerName() {
        return sellerName;
    }
}
