package com.airline.booking.service;

import com.airline.booking.dto.BookingCreatedEvent;
import com.airline.booking.dto.BookingDto;
import com.airline.booking.dto.CreateBookingRequest;
import com.airline.booking.model.Booking;
import com.airline.booking.repository.BookingRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public BookingService(BookingRepository bookingRepository, KafkaTemplate<String, Object> kafkaTemplate) {
        this.bookingRepository = bookingRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public BookingDto createBooking(CreateBookingRequest request) {
        Booking booking = new Booking();
        booking.setFlightId(request.getFlightId());
        booking.setPassengerId(request.getPassengerId());
        booking.setBookingDate(LocalDateTime.now());
        booking.setStatus("CONFIRMED");

        Booking savedBooking = bookingRepository.save(booking);

        // Publish event to Kafka
        BookingCreatedEvent event = new BookingCreatedEvent(
                savedBooking.getId(),
                savedBooking.getFlightId(),
                savedBooking.getPassengerId(),
                savedBooking.getStatus()
        );
        kafkaTemplate.send("booking-events", event);

        return mapToDto(savedBooking);
    }

    public List<BookingDto> getAllBookings() {
        return bookingRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public BookingDto getBookingById(Long id) {
        return bookingRepository.findById(id)
                .map(this::mapToDto)
                .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + id));
    }

    private BookingDto mapToDto(Booking booking) {
        return new BookingDto(
                booking.getId(),
                booking.getFlightId(),
                booking.getPassengerId(),
                booking.getBookingDate(),
                booking.getStatus()
        );
    }
}
