package com.airline.booking.flight.service;

import com.airline.booking.dto.CreateFlightRequest;
import com.airline.booking.dto.FlightDto;
import com.airline.booking.flight.model.Flight;
import com.airline.booking.flight.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public FlightDto createFlight(CreateFlightRequest request) {
        Flight flight = new Flight();
        flight.setFlightNumber(request.getFlightNumber());
        flight.setOrigin(request.getOrigin());
        flight.setDestination(request.getDestination());
        flight.setDepartureTime(request.getDepartureTime());
        flight.setArrivalTime(request.getArrivalTime());
        flight.setAvailableSeats(request.getAvailableSeats());
        flight.setPrice(request.getPrice());

        Flight savedFlight = flightRepository.save(flight);
        return mapToDto(savedFlight);
    }

    public List<FlightDto> getAllFlights() {
        return flightRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public FlightDto getFlightById(Long id) {
        return flightRepository.findById(id)
                .map(this::mapToDto)
                .orElseThrow(() -> new RuntimeException("Flight not found with ID: " + id));
    }

    private FlightDto mapToDto(Flight flight) {
        return new FlightDto(
                flight.getId(),
                flight.getFlightNumber(),
                flight.getOrigin(),
                flight.getDestination(),
                flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getAvailableSeats(),
                flight.getPrice()
        );
    }
}
