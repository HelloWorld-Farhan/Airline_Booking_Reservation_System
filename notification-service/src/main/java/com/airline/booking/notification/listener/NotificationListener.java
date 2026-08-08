package com.airline.booking.notification.listener;

import com.airline.booking.dto.BookingCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    @KafkaListener(topics = "booking-events", groupId = "notification-group")
    public void handleBookingCreatedEvent(BookingCreatedEvent event) {
        // Simulate sending a notification (Email/SMS)
        System.out.println("=================================================");
        System.out.println("🔔 Notification Service: New Booking Received!");
        System.out.println("Booking ID: " + event.getBookingId());
        System.out.println("Passenger ID: " + event.getPassengerId());
        System.out.println("Flight ID: " + event.getFlightId());
        System.out.println("Status: " + event.getStatus());
        System.out.println("📧 Sending confirmation email to passenger...");
        System.out.println("=================================================");
    }
}
