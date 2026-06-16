package com.reportGenerator.reportGenerator.dto;

import java.util.List;

public class ReportDto {

    private String companyName;

    private String reportTitle;

    private String generatedDate;

    private String summary;

    private int revenueGrowth;

    private int customerGrowth;

    private int profitMargin;

    // =======================
    // Sales Dashboard
    // =======================

    private String totalRevenue;

    private int totalOrders;

    private int totalCustomers;

    private int totalEmployees;

    private int totalBranches;

    // =======================
    // Dynamic Product Table
    // =======================

    private List<ProductDto> products;

    // =======================
    // Getters & Setters
    // =======================

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getReportTitle() {
        return reportTitle;
    }

    public void setReportTitle(String reportTitle) {
        this.reportTitle = reportTitle;
    }

    public String getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(String generatedDate) {
        this.generatedDate = generatedDate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getRevenueGrowth() {
        return revenueGrowth;
    }

    public void setRevenueGrowth(int revenueGrowth) {
        this.revenueGrowth = revenueGrowth;
    }

    public int getCustomerGrowth() {
        return customerGrowth;
    }

    public void setCustomerGrowth(int customerGrowth) {
        this.customerGrowth = customerGrowth;
    }

    public int getProfitMargin() {
        return profitMargin;
    }

    public void setProfitMargin(int profitMargin) {
        this.profitMargin = profitMargin;
    }

    public String getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(String totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(int totalOrders) {
        this.totalOrders = totalOrders;
    }

    public int getTotalCustomers() {
        return totalCustomers;
    }

    public void setTotalCustomers(int totalCustomers) {
        this.totalCustomers = totalCustomers;
    }

    public int getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(int totalEmployees) {
        this.totalEmployees = totalEmployees;
    }

    public int getTotalBranches() {
        return totalBranches;
    }

    public void setTotalBranches(int totalBranches) {
        this.totalBranches = totalBranches;
    }

    public List<ProductDto> getProducts() {
        return products;
    }

    public void setProducts(List<ProductDto> products) {
        this.products = products;
    }
}