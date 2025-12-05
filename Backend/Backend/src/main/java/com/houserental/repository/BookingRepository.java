package com.houserental.repository;

import com.houserental.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByRenterId(Long renterId);
    List<Booking> findByPropertyOwnerId(Long ownerId);
    List<Booking> findByPropertyId(Long propertyId);
}