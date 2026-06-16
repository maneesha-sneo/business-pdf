package com.reportGenerator.reportGenerator.controller;

import com.reportGenerator.reportGenerator.dto.ReportDto;
import com.reportGenerator.reportGenerator.service.PdfService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ReportController {

    private final PdfService pdfService;

    public ReportController(PdfService pdfService) {
        this.pdfService = pdfService;
    }

    @GetMapping("/report/view")
    public String reportView(
            @RequestParam(defaultValue = "18") int revenue,
            @RequestParam(defaultValue = "25") int customer,
            @RequestParam(defaultValue = "12") int profit,
            Model model) {

        ReportDto report = new ReportDto();

        report.setCompanyName("ABC Technologies Pvt Ltd");
        report.setReportTitle("Corporate Performance Dashboard");
        report.setGeneratedDate("15 June 2026");

        report.setSummary(
                "Revenue increased significantly compared to last quarter. "
                        + "Customer acquisition improved while maintaining healthy profit margins."
        );

        report.setRevenueGrowth(revenue);
        report.setCustomerGrowth(customer);
        report.setProfitMargin(profit);

        report.setTotalRevenue("$12.8 Million");
        report.setTotalOrders(24580);
        report.setTotalCustomers(18240);
        report.setTotalEmployees(580);
        report.setTotalBranches(32);

        model.addAttribute("report", report);

        return "report";
    }

    @GetMapping("/download-pdf")
    public ResponseEntity<byte[]> downloadPdf(
            @RequestParam(defaultValue = "18") int revenue,
            @RequestParam(defaultValue = "25") int customer,
            @RequestParam(defaultValue = "12") int profit
    ) throws Exception {

        String url = "http://localhost:8080/report/view"
                + "?revenue=" + revenue
                + "&customer=" + customer
                + "&profit=" + profit;

        byte[] pdf = pdfService.generatePdf(url);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=CorporateBusinessReport.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(pdf.length)
                .body(pdf);
    }
}