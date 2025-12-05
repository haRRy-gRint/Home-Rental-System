package com.houserental.service;

import com.houserental.model.Booking;
import com.houserental.model.BookingStatus;
import com.houserental.model.Property;
import com.houserental.model.User;
import com.houserental.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private PropertyService propertyService;
    
    @Autowired
    private UserService userService;
    
    // Create booking
    public Booking createBooking(Booking booking, Long renterId, Long propertyId) {
        User renter = userService.getUserById(renterId);
        Property property = propertyService.getPropertyById(propertyId);
        
        if (!property.getIsAvailable()) {
            throw new RuntimeException("Property is not available for booking");
        }
        
        booking.setRenter(renter);
        booking.setProperty(property);
        booking.setStatus(BookingStatus.PENDING);
        
        // Calculate total amount (rent per month * number of months)
        long months = ChronoUnit.MONTHS.between(booking.getStartDate(), booking.getEndDate());
        if (months < 1) months = 1;
        booking.setTotalAmount(property.getRent() * months);
        
        return bookingRepository.save(booking);
    }
    
    // Get all bookings (for admin)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    // Get bookings by renter
    public List<Booking> getBookingsByRenter(Long renterId) {
        return bookingRepository.findByRenterId(renterId);
    }
    
    // Get bookings for owner's properties
    public List<Booking> getBookingsForOwner(Long ownerId) {
        return bookingRepository.findByPropertyOwnerId(ownerId);
    }
    
    // Get booking by ID
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }
    
    // Update booking status (by owner)
    public Booking updateBookingStatus(Long bookingId, BookingStatus status, Long ownerId) {
        Booking booking = getBookingById(bookingId);
        
        // Check if user is the property owner
        if (!booking.getProperty().getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("You are not authorized to update this booking");
        }
        
        booking.setStatus(status);
        return bookingRepository.save(booking);
    }
    
    // Cancel booking (by renter)
    public Booking cancelBooking(Long bookingId, Long renterId) {
        Booking booking = getBookingById(bookingId);
        
        // Check if user is the renter
        if (!booking.getRenter().getId().equals(renterId)) {
            throw new RuntimeException("You are not authorized to cancel this booking");
        }
        
        booking.setStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }
    
    // Delete booking (admin only)
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}