package com.reportGenerator.reportGenerator.service;

import com.microsoft.playwright.*;
import org.springframework.stereotype.Service;

@Service
public class PdfService {

    public byte[] generatePdf(String url) throws Exception {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(true)
            );

            Page page = browser.newPage();

            page.navigate(url);

            page.waitForLoadState();

            byte[] pdf = page.pdf(
                    new Page.PdfOptions()
                            .setFormat("A4")
                            .setPrintBackground(true)
                            .setDisplayHeaderFooter(false)
            );

            browser.close();

            return pdf;
        }
    }
}