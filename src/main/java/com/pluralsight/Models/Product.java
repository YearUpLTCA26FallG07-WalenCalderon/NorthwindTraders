package com.pluralsight.Models;

import java.math.BigDecimal;

public class Product {
    private int productId;
    private String productName;
    private BigDecimal unitPrice;
    private int unitsInStock;

    public Product(int productId, String productName, BigDecimal unitPrice, int unitsInStock) {
        this.productId = productId;
        this.productName = productName;



        this.unitPrice = unitPrice;
        this.unitsInStock = unitsInStock;
    }


    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getUnitsInStock() {
        return unitsInStock;
    }

    public void setUnitsInStock(int unitsInStock) {
        this.unitsInStock = unitsInStock;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", unitPrice=" + unitPrice +
                ", unitsInStock=" + unitsInStock +
                '}';
    }
}
