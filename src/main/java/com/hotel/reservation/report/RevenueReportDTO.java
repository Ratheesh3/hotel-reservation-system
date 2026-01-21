package com.hotel.reservation.report;

public class RevenueReportDTO {
    private long billsCount;
    private double totalRevenue;

    public RevenueReportDTO(long billsCount, double totalRevenue) {
        this.billsCount = billsCount;
        this.totalRevenue = totalRevenue;
    }

    public long getBillsCount() { return billsCount; }
    public double getTotalRevenue() { return totalRevenue; }
}
