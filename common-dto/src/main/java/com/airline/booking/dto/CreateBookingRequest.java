package com.airline.booking.dto;

public class CreateBookingRequest {
    private Long flightId;
    private Long passengerId;

    public CreateBookingRequest() {}

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }

    public Long getPassengerId() { return passengerId; }
    public void setPassengerId(Long passengerId) { this.passengerId = passengerId; }
}
