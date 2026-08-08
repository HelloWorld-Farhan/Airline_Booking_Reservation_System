package com.airline.booking.passenger.service;

import com.airline.booking.dto.CreatePassengerRequest;
import com.airline.booking.dto.PassengerDto;
import com.airline.booking.passenger.model.Passenger;
import com.airline.booking.passenger.repository.PassengerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PassengerService {

    private final PassengerRepository passengerRepository;

    public PassengerService(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    public PassengerDto createPassenger(CreatePassengerRequest request) {
        Passenger passenger = new Passenger();
        passenger.setFirstName(request.getFirstName());
        passenger.setLastName(request.getLastName());
        passenger.setEmail(request.getEmail());
        passenger.setPassportNumber(request.getPassportNumber());

        Passenger savedPassenger = passengerRepository.save(passenger);
        return mapToDto(savedPassenger);
    }

    public List<PassengerDto> getAllPassengers() {
        return passengerRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public PassengerDto getPassengerById(Long id) {
        return passengerRepository.findById(id)
                .map(this::mapToDto)
                .orElseThrow(() -> new RuntimeException("Passenger not found with ID: " + id));
    }

    private PassengerDto mapToDto(Passenger passenger) {
        return new PassengerDto(
                passenger.getId(),
                passenger.getFirstName(),
                passenger.getLastName(),
                passenger.getEmail(),
                passenger.getPassportNumber()
        );
    }
}
