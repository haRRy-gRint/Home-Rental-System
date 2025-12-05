package com.houserental.service;

import com.houserental.model.Property;
import com.houserental.model.User;
import com.houserental.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {
    
    @Autowired
    private PropertyRepository propertyRepository;
    
    @Autowired
    private UserService userService;
    
    // Create new property
    public Property createProperty(Property property, Long ownerId) {
        User owner = userService.getUserById(ownerId);
        property.setOwner(owner);
        property.setIsAvailable(true);
        return propertyRepository.save(property);
    }
    
    // Get all properties
    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }
    
    // Get property by ID
    public Property getPropertyById(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));
    }
    
    // Get properties by owner
    public List<Property> getPropertiesByOwner(Long ownerId) {
        return propertyRepository.findByOwnerId(ownerId);
    }
    
    // Search properties by city
    public List<Property> searchByCity(String city) {
        return propertyRepository.findByCity(city);
    }
    
    // Search properties by rent range
    public List<Property> searchByRentRange(Double minRent, Double maxRent) {
        return propertyRepository.findByRentBetween(minRent, maxRent);
    }
    
    // Get available properties
    public List<Property> getAvailableProperties() {
        return propertyRepository.findByIsAvailable(true);
    }
    
    // Update property
    public Property updateProperty(Long id, Property propertyDetails, Long ownerId) {
        Property property = getPropertyById(id);
        
        // Check if the user is the owner
        if (!property.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("You are not authorized to update this property");
        }
        
        property.setTitle(propertyDetails.getTitle());
        property.setDescription(propertyDetails.getDescription());
        property.setAddress(propertyDetails.getAddress());
        property.setCity(propertyDetails.getCity());
        property.setState(propertyDetails.getState());
        property.setRent(propertyDetails.getRent());
        property.setBedrooms(propertyDetails.getBedrooms());
        property.setBathrooms(propertyDetails.getBathrooms());
        property.setSquareFeet(propertyDetails.getSquareFeet());
        property.setPropertyType(propertyDetails.getPropertyType());
        property.setIsAvailable(propertyDetails.getIsAvailable());
        
        if (propertyDetails.getImageUrl() != null) {
            property.setImageUrl(propertyDetails.getImageUrl());
        }
        
        return propertyRepository.save(property);
    }
    
    // Delete property
    public void deleteProperty(Long id, Long ownerId) {
        Property property = getPropertyById(id);
        
        // Check if the user is the owner
        if (!property.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("You are not authorized to delete this property");
        }
        
        propertyRepository.deleteById(id);
    }
    
    // Admin: Delete any property
    public void adminDeleteProperty(Long id) {
        propertyRepository.deleteById(id);
    }
}