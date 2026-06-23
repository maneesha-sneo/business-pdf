package com.reportGenerator.reportGenerator.controller;

import com.reportGenerator.reportGenerator.dto.ReportDto;
import com.reportGenerator.reportGenerator.service.PdfService;
import com.reportGenerator.reportGenerator.service.ReportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/report")
public class ReportController {

    private final PdfService pdfService;
    private final ReportService reportService;

    public ReportController(PdfService pdfService,
                            ReportService reportService) {

        this.pdfService = pdfService;
        this.reportService = reportService;
    }

    @GetMapping("/dashboard")
    public String dashboard(
            @RequestParam Long id,
            Model model) throws Exception {

        ReportDto report = reportService.getReport(id);

        model.addAttribute("report", report);

        return "dashboard";
    }

    @GetMapping("/view")
    public String reportView(
            @RequestParam Long id,
            Model model) {

        ReportDto report = reportService.getReport(id);

        model.addAttribute("report", report);

        return "report";
    }

    @GetMapping("/json")
    @ResponseBody
    public ReportDto getJson(@RequestParam Long id) {

        return reportService.getReport(id);

    }

    @GetMapping("/download-pdf")
    public ResponseEntity<byte[]> downloadPdf(
            @RequestParam Long id) throws Exception {

        String url = String.format(
                "http://localhost:8080/report/view?id=%d",
                id
        );

        byte[] pdf = pdfService.generatePdf(url);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=BusinessReport.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}