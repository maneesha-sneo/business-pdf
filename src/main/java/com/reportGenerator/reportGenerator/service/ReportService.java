package com.reportGenerator.reportGenerator.service;

import com.reportGenerator.reportGenerator.dto.ReportDto;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ReportService {

    public ReportDto getReport(Long id) {

        ReportDto report = new ReportDto();

        // Later these values will come from DB

        report.setCompanyName("ABC Technologies Pvt Ltd");
        report.setReportTitle("Corporate Performance Dashboard");
        report.setGeneratedDate(LocalDate.now().toString());

        report.setSummary("Revenue increased significantly compared to last quarter.");

        report.setRevenueGrowth(18);
        report.setCustomerGrowth(25);
        report.setProfitMargin(12);

        report.setTotalRevenue("$12.8 Million");
        report.setTotalOrders(24580);
        report.setTotalCustomers(18240);
        report.setTotalEmployees(580);
        report.setTotalBranches(32);

        return report;
    }
}