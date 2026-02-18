package com.klu.retailorder.controller;

import com.klu.retailorder.service.ReportService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/total-sales")
    public double getTotalSales() {
        return reportService.getTotalSales();
    }
}
