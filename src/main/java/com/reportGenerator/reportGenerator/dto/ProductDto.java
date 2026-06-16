package com.reportGenerator.reportGenerator.dto;

public class ProductDto {

    private String productName;
    private String category;
    private int unitsSold;
    private String revenue;
    private String status;

    public ProductDto() {
    }

    public ProductDto(String productName,
                      String category,
                      int unitsSold,
                      String revenue,
                      String status) {

        this.productName = productName;
        this.category = category;
        this.unitsSold = unitsSold;
        this.revenue = revenue;
        this.status = status;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getUnitsSold() {
        return unitsSold;
    }

    public void setUnitsSold(int unitsSold) {
        this.unitsSold = unitsSold;
    }

    public String getRevenue() {
        return revenue;
    }

    public void setRevenue(String revenue) {
        this.revenue = revenue;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}