package com.houserental.controller;

import com.houserental.model.Booking;
import com.houserental.model.BookingStatus;
import com.houserental.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:3000")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    // Create booking
    @PostMapping("/renter/{renterId}/property/{propertyId}")
    public ResponseEntity<?> createBooking(
            @RequestBody Booking booking, 
            @PathVariable Long renterId, 
            @PathVariable Long propertyId) {
        try {
            Booking newBooking = bookingService.createBooking(booking, renterId, propertyId);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Booking created successfully");
            response.put("booking", newBooking);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    // Get bookings by renter
    @GetMapping("/renter/{renterId}")
    public ResponseEntity<List<Booking>> getBookingsByRenter(@PathVariable Long renterId) {
        return ResponseEntity.ok(bookingService.getBookingsByRenter(renterId));
    }
    
    // Get bookings for owner
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Booking>> getBookingsForOwner(@PathVariable Long ownerId) {
        return ResponseEntity.ok(bookingService.getBookingsForOwner(ownerId));
    }
    
    // Get booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getBookingById(@PathVariable Long id) {
        try {
            Booking booking = bookingService.getBookingById(id);
            return ResponseEntity.ok(booking);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    // Update booking status (by owner) - FIXED: Use RequestBody instead of RequestParam
    @PutMapping("/{id}/status/owner/{ownerId}")
    public ResponseEntity<?> updateBookingStatus(
            @PathVariable Long id, 
            @RequestBody Map<String, String> request, // Changed to RequestBody
            @PathVariable Long ownerId) {
        try {
            String statusStr = request.get("status");
            BookingStatus status = BookingStatus.valueOf(statusStr.toUpperCase());
            
            Booking updatedBooking = bookingService.updateBookingStatus(id, status, ownerId);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Booking status updated successfully");
            response.put("booking", updatedBooking);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    // Cancel booking (by renter)
    @PutMapping("/{id}/cancel/renter/{renterId}")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id, @PathVariable Long renterId) {
        try {
            Booking cancelledBooking = bookingService.cancelBooking(id, renterId);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Booking cancelled successfully");
            response.put("booking", cancelledBooking);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}