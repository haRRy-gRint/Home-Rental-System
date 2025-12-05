package com.houserental.repository;

import com.houserental.model.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
    List<Property> findByOwnerId(Long ownerId);
    List<Property> findByCity(String city);
    List<Property> findByRentBetween(Double minRent, Double maxRent);
    List<Property> findByIsAvailable(Boolean isAvailable);
}