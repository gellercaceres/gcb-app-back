package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.SalesReportService;
import gcb_app.demo.infrastructure.adapter.in.web.dto.DailyCashResponse;
import gcb_app.demo.infrastructure.adapter.in.web.dto.SalesReportResponse;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class SalesReportController {

    private final SalesReportService salesReportService;

    public SalesReportController(SalesReportService salesReportService) {
        this.salesReportService = salesReportService;
    }

    /**
     * Get daily sales report for a specific date
     * GET /api/reports/sales/daily?date=2026-03-29
     */
    @GetMapping("/sales/daily")
    public SalesReportResponse getDailySalesReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return salesReportService.getDailySalesReport(date);
    }

    /**
     * Get sales report for a date range
     * GET /api/reports/sales/range?startDate=2026-03-20&endDate=2026-03-29
     */
    @GetMapping("/sales/range")
    public List<SalesReportResponse> getSalesReportByRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return salesReportService.getSalesReportByRange(startDate, endDate);
    }

    /**
     * Get daily cash report (breakdown by payment method) for a specific date
     * GET /api/reports/cash/daily?date=2026-03-29
     */
    @GetMapping("/cash/daily")
    public DailyCashResponse getDailyCashReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return salesReportService.getDailyCashReport(date);
    }

    /**
     * Get daily cash report for a date range
     * GET /api/reports/cash/range?startDate=2026-03-20&endDate=2026-03-29
     */
    @GetMapping("/cash/range")
    public List<DailyCashResponse> getDailyCashReportByRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return salesReportService.getDailyCashReportByRange(startDate, endDate);
    }
}
