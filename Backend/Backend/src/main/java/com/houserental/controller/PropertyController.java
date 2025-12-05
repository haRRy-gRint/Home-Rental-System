package com.houserental.controller;

import com.houserental.model.Property;
import com.houserental.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/properties")
@CrossOrigin(origins = "http://localhost:3000")
public class PropertyController {
    
    @Autowired
    private PropertyService propertyService;
    
    // Create property
    @PostMapping("/owner/{ownerId}")
    public ResponseEntity<?> createProperty(@RequestBody Property property, @PathVariable Long ownerId) {
        try {
            Property newProperty = propertyService.createProperty(property, ownerId);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Property created successfully");
            response.put("property", newProperty);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    // Get all properties
    @GetMapping
    public ResponseEntity<List<Property>> getAllProperties() {
        return ResponseEntity.ok(propertyService.getAllProperties());
    }
    
    // Get available properties
    @GetMapping("/available")
    public ResponseEntity<List<Property>> getAvailableProperties() {
        return ResponseEntity.ok(propertyService.getAvailableProperties());
    }
    
    // Get property by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getPropertyById(@PathVariable Long id) {
        try {
            Property property = propertyService.getPropertyById(id);
            return ResponseEntity.ok(property);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    // Get properties by owner
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Property>> getPropertiesByOwner(@PathVariable Long ownerId) {
        return ResponseEntity.ok(propertyService.getPropertiesByOwner(ownerId));
    }
    
    // Search by city
    @GetMapping("/search/city/{city}")
    public ResponseEntity<List<Property>> searchByCity(@PathVariable String city) {
        return ResponseEntity.ok(propertyService.searchByCity(city));
    }
    
    // Search by rent range
    @GetMapping("/search/rent")
    public ResponseEntity<List<Property>> searchByRentRange(
            @RequestParam Double minRent, 
            @RequestParam Double maxRent) {
        return ResponseEntity.ok(propertyService.searchByRentRange(minRent, maxRent));
    }
    
    // Update property
    @PutMapping("/{id}/owner/{ownerId}")
    public ResponseEntity<?> updateProperty(
            @PathVariable Long id, 
            @RequestBody Property property, 
            @PathVariable Long ownerId) {
        try {
            Property updatedProperty = propertyService.updateProperty(id, property, ownerId);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Property updated successfully");
            response.put("property", updatedProperty);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    // Delete property
    @DeleteMapping("/{id}/owner/{ownerId}")
    public ResponseEntity<?> deleteProperty(@PathVariable Long id, @PathVariable Long ownerId) {
        try {
            propertyService.deleteProperty(id, ownerId);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Property deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}