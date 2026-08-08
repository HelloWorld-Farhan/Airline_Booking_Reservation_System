package com.airline.booking.dto;

public class BookingCreatedEvent {
    private Long bookingId;
    private Long flightId;
    private Long passengerId;
    private String status;

    public BookingCreatedEvent() {}

    public BookingCreatedEvent(Long bookingId, Long flightId, Long passengerId, String status) {
        this.bookingId = bookingId;
        this.flightId = flightId;
        this.passengerId = passengerId;
        this.status = status;
    }

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }

    public Long getPassengerId() { return passengerId; }
    public void setPassengerId(Long passengerId) { this.passengerId = passengerId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
