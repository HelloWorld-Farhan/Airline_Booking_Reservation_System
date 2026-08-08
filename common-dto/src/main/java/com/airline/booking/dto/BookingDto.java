package com.airline.booking.dto;

import java.time.LocalDateTime;

public class BookingDto {
    private Long id;
    private Long flightId;
    private Long passengerId;
    private LocalDateTime bookingDate;
    private String status;

    public BookingDto() {}

    public BookingDto(Long id, Long flightId, Long passengerId, LocalDateTime bookingDate, String status) {
        this.id = id;
        this.flightId = flightId;
        this.passengerId = passengerId;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }

    public Long getPassengerId() { return passengerId; }
    public void setPassengerId(Long passengerId) { this.passengerId = passengerId; }

    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
