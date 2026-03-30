package gcb_app.demo.infrastructure.adapter.in.web.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DailyCashResponse {

    private LocalDate date;
    private Integer totalTransactions;
    private BigDecimal totalCash;
    private BigDecimal totalCard;
    private BigDecimal totalTransfer;
    private BigDecimal totalRevenue;
    private BigDecimal totalDiscount;
    private BigDecimal netIncome;

    public DailyCashResponse(LocalDate date, Integer totalTransactions, BigDecimal totalCash, 
                            BigDecimal totalCard, BigDecimal totalTransfer, BigDecimal totalRevenue,
                            BigDecimal totalDiscount, BigDecimal netIncome) {
        this.date = date;
        this.totalTransactions = totalTransactions;
        this.totalCash = totalCash;
        this.totalCard = totalCard;
        this.totalTransfer = totalTransfer;
        this.totalRevenue = totalRevenue;
        this.totalDiscount = totalDiscount;
        this.netIncome = netIncome;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Integer getTotalTransactions() {
        return totalTransactions;
    }

    public void setTotalTransactions(Integer totalTransactions) {
        this.totalTransactions = totalTransactions;
    }

    public BigDecimal getTotalCash() {
        return totalCash;
    }

    public void setTotalCash(BigDecimal totalCash) {
        this.totalCash = totalCash;
    }

    public BigDecimal getTotalCard() {
        return totalCard;
    }

    public void setTotalCard(BigDecimal totalCard) {
        this.totalCard = totalCard;
    }

    public BigDecimal getTotalTransfer() {
        return totalTransfer;
    }

    public void setTotalTransfer(BigDecimal totalTransfer) {
        this.totalTransfer = totalTransfer;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public BigDecimal getTotalDiscount() {
        return totalDiscount;
    }

    public void setTotalDiscount(BigDecimal totalDiscount) {
        this.totalDiscount = totalDiscount;
    }

    public BigDecimal getNetIncome() {
        return netIncome;
    }

    public void setNetIncome(BigDecimal netIncome) {
        this.netIncome = netIncome;
    }
}
