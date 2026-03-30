package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.Sale;
import gcb_app.demo.infrastructure.adapter.in.web.dto.DailyCashResponse;
import gcb_app.demo.infrastructure.adapter.in.web.dto.SalesReportResponse;
import gcb_app.demo.infrastructure.security.TenantContext;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SalesReportService {

    private final SaleService saleService;

    public SalesReportService(SaleService saleService) {
        this.saleService = saleService;
    }

    /**
     * Get daily sales report for a specific date
     */
    public SalesReportResponse getDailySalesReport(LocalDate date) {
        Long currentStoreId = requireStoreId();
        
        List<Sale> sales = saleService.findAll().stream()
                .filter(sale -> sale.getSaleDate().toLocalDate().equals(date))
                .collect(Collectors.toList());

        if (sales.isEmpty()) {
            return new SalesReportResponse(date, 0, BigDecimal.ZERO, BigDecimal.ZERO, 
                    BigDecimal.ZERO, BigDecimal.ZERO);
        }

        Integer totalSales = sales.size();
        BigDecimal totalRevenue = sales.stream()
                .map(Sale::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalDiscount = sales.stream()
                .map(Sale::getDiscount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal netRevenue = sales.stream()
                .map(Sale::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal averageTicket = netRevenue.divide(new BigDecimal(totalSales), 2);

        return new SalesReportResponse(date, totalSales, totalRevenue, totalDiscount, netRevenue, averageTicket);
    }

    /**
     * Get daily cash report with payment method breakdown
     */
    public DailyCashResponse getDailyCashReport(LocalDate date) {
        Long currentStoreId = requireStoreId();
        
        List<Sale> sales = saleService.findAll().stream()
                .filter(sale -> sale.getSaleDate().toLocalDate().equals(date))
                .collect(Collectors.toList());

        if (sales.isEmpty()) {
            return new DailyCashResponse(date, 0, BigDecimal.ZERO, BigDecimal.ZERO, 
                    BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
        }

        Integer totalTransactions = sales.size();
        
        BigDecimal totalCash = sales.stream()
                .filter(s -> "CASH".equalsIgnoreCase(s.getPaymentMethod()))
                .map(Sale::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalCard = sales.stream()
                .filter(s -> "CARD".equalsIgnoreCase(s.getPaymentMethod()))
                .map(Sale::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalTransfer = sales.stream()
                .filter(s -> "TRANSFER".equalsIgnoreCase(s.getPaymentMethod()))
                .map(Sale::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalRevenue = sales.stream()
                .map(Sale::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalDiscount = sales.stream()
                .map(Sale::getDiscount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal netIncome = sales.stream()
                .map(Sale::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new DailyCashResponse(date, totalTransactions, totalCash, totalCard, totalTransfer, 
                totalRevenue, totalDiscount, netIncome);
    }

    /**
     * Get sales report for a date range
     */
    public List<SalesReportResponse> getSalesReportByRange(LocalDate startDate, LocalDate endDate) {
        Long currentStoreId = requireStoreId();
        
        List<SalesReportResponse> reports = new ArrayList<>();
        
        LocalDate current = startDate;
        while (!current.isAfter(endDate)) {
            reports.add(getDailySalesReport(current));
            current = current.plusDays(1);
        }

        return reports;
    }

    /**
     * Get daily cash report for a date range
     */
    public List<DailyCashResponse> getDailyCashReportByRange(LocalDate startDate, LocalDate endDate) {
        Long currentStoreId = requireStoreId();
        
        List<DailyCashResponse> reports = new ArrayList<>();
        
        LocalDate current = startDate;
        while (!current.isAfter(endDate)) {
            reports.add(getDailyCashReport(current));
            current = current.plusDays(1);
        }

        return reports;
    }

    private Long requireStoreId() {
        Long storeId = TenantContext.getStoreId();
        if (storeId == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, 
                    "Tenant context not found");
        }
        return storeId;
    }
}
