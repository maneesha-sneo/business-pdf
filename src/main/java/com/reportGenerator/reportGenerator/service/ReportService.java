package com.reportGenerator.reportGenerator.service;

import com.reportGenerator.reportGenerator.dto.ProductDto;
import com.reportGenerator.reportGenerator.dto.ReportDto;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReportService {

    public ReportDto getReportData() {

        ReportDto report = new ReportDto();

        // ===========================
        // Company Information
        // ===========================

        report.setCompanyName("ABC Technologies Pvt Ltd");

        report.setReportTitle("Corporate Business Performance Report");

        report.setGeneratedDate(
                LocalDate.now()
                        .format(DateTimeFormatter.ofPattern("dd MMMM yyyy"))
        );

        report.setSummary(
                "ABC Technologies has shown exceptional business growth during the current financial year with strong revenue generation, improved customer acquisition, increased profitability and outstanding operational performance across all business units."
        );

        // ===========================
        // KPI
        // ===========================

        report.setRevenueGrowth(18);

        report.setCustomerGrowth(25);

        report.setProfitMargin(12);

        // ===========================
        // Dashboard Cards
        // ===========================

        report.setTotalRevenue("$12.8 Million");

        report.setTotalOrders(24580);

        report.setTotalCustomers(18240);

        report.setTotalEmployees(580);

        report.setTotalBranches(32);

        // ===========================
        // Product Table
        // ===========================

        List<ProductDto> products = new ArrayList<>();

        products.add(
                new ProductDto(
                        "Laptop Pro X",
                        "Electronics",
                        4200,
                        "$2.1M",
                        "Excellent")
        );

        products.add(
                new ProductDto(
                        "Smart Phone Ultra",
                        "Electronics",
                        3800,
                        "$1.8M",
                        "High")
        );

        products.add(
                new ProductDto(
                        "Tablet Air",
                        "Electronics",
                        2500,
                        "$980K",
                        "Medium")
        );

        products.add(
                new ProductDto(
                        "Smart Watch",
                        "Wearables",
                        1900,
                        "$720K",
                        "Good")
        );

        products.add(
                new ProductDto(
                        "Bluetooth Speaker",
                        "Accessories",
                        1200,
                        "$410K",
                        "Low")
        );

        report.setProducts(products);

        return report;

    }

}