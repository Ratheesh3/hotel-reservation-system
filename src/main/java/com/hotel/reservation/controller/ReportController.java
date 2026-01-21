package com.hotel.reservation.controller;

import com.hotel.reservation.report.RevenueReportDTO;
import com.hotel.reservation.repository.BillRepository;
import com.hotel.reservation.dao.ReservationDAO;
import com.hotel.reservation.model.Reservation;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin
public class ReportController {

    private final ReservationDAO reservationDAO;
    private final BillRepository billRepository;

    public ReportController(ReservationDAO reservationDAO, BillRepository billRepository) {
        this.reservationDAO = reservationDAO;
        this.billRepository = billRepository;
    }

    // Reservations between dates (check-in range)
    @GetMapping("/reservations")
    public List<Reservation> reservations(@RequestParam LocalDate from, @RequestParam LocalDate to) {
        return reservationDAO.findByDateRange(from, to);
    }

    // Revenue between dates (bill generated date range)
    @GetMapping("/revenue")
    public RevenueReportDTO revenue(@RequestParam LocalDate from, @RequestParam LocalDate to) {
        LocalDateTime start = from.atStartOfDay();
        LocalDateTime end = to.plusDays(1).atStartOfDay().minusSeconds(1);

        double sum = billRepository.sumRevenue(start, end);
        long count = billRepository.countBills(start, end);

        return new RevenueReportDTO(count, sum);
    }
}
