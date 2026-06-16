package com.propertybooking.service.impl;

import com.propertybooking.dto.request.PropertyAvailabilityRequestDto;
import com.propertybooking.dto.response.PropertyAvailabilityResponseDto;
import com.propertybooking.entity.Property;
import com.propertybooking.entity.PropertyAvailability;
import com.propertybooking.exception.InvalidBookingException;
import com.propertybooking.exception.ResourceNotFoundException;
import com.propertybooking.mapper.PropertyAvailabilityMapper;
import com.propertybooking.repository.PropertyAvailabilityRepository;
import com.propertybooking.repository.PropertyRepository;
import com.propertybooking.service.PropertyAvailabilityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PropertyAvailabilityServiceImpl implements PropertyAvailabilityService {

    private final PropertyRepository propertyRepository;
    private final PropertyAvailabilityRepository availabilityRepository;
    private final PropertyAvailabilityMapper availabilityMapper;

    // CREATE AVAILABILITY
    @Override
    public PropertyAvailabilityResponseDto createAvailability(PropertyAvailabilityRequestDto request) {
        log.info("Creating availability for property with ID: {}", request.getPropertyId());

        Property property = propertyRepository.findById(request.getPropertyId())
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with ID: "
                        + request.getPropertyId()));

        validateDateRange(request.getAvailableFrom(), request.getAvailableTo());

        PropertyAvailability availability = PropertyAvailability.builder()
                .property(property)
                .availableFrom(request.getAvailableFrom())
                .availableTo(request.getAvailableTo())
                .build();

        PropertyAvailability saved = availabilityRepository.save(availability);

        log.info("Availability created successfully for property with ID: {}", saved.getId());
        return availabilityMapper.toResponse(saved);
    }

    // GET AVAILABILITY BY ID
    @Override
    @Transactional(readOnly = true)
    public PropertyAvailabilityResponseDto getAvailabilityById(Long availabilityId) {
        log.info("Getting availability for property with ID: {}", availabilityId);

        PropertyAvailability availability = availabilityRepository.findById(availabilityId)
                .orElseThrow(() -> new ResourceNotFoundException("Availability not found with ID: "
                        + availabilityId));

        return availabilityMapper.toResponse(availability);
    }

    // GET PROPERTY AVAILABILITY
    @Override
    @Transactional(readOnly = true)
    public List<PropertyAvailabilityResponseDto> getAvailabilityByProperty(Long propertyId) {
        log.info("Fetching all availabilities for property ID: {}", propertyId);

        propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with ID: "
                        + propertyId));

        return availabilityRepository.getAvailabilityByProperty(propertyId)
                .stream()
                .map(availabilityMapper::toResponse)
                .toList();
    }

    // GET ALL AVAILABILITY
    @Override
    @Transactional(readOnly = true)
    public List<PropertyAvailabilityResponseDto> getAllAvailability() {
        log.info("Fetching all availabilities");

        return availabilityRepository.findAll()
                .stream()
                .map(availabilityMapper::toResponse)
                .toList();
    }

    // UPDATE AVAILABILITY
    @Override
    public PropertyAvailabilityResponseDto updateAvailability(Long availabilityId,
                                                              PropertyAvailabilityRequestDto request) {
        log.info("Updating availability for property with ID: {}", availabilityId);

        PropertyAvailability availability = availabilityRepository.findById(availabilityId)
                .orElseThrow(() -> new ResourceNotFoundException("Availability not found with ID: "
                        + availabilityId));

        validateDateRange(request.getAvailableFrom(), request.getAvailableTo());

        availability.setAvailableFrom(request.getAvailableFrom());
        availability.setAvailableTo(request.getAvailableTo());

        PropertyAvailability updated = availabilityRepository.save(availability);

        log.info("Availability updated successfully with ID: {}", availabilityId);
        return availabilityMapper.toResponse(updated);
    }

    // DELETE AVAILABILITY
    @Override
    public void deleteAvailability(Long availabilityId) {
        log.info("Deleting availability for property with ID: {}", availabilityId);

        PropertyAvailability availability = availabilityRepository.findById(availabilityId)
                .orElseThrow(() -> new ResourceNotFoundException("Availability not found with ID: "
                        + availabilityId));

        availabilityRepository.delete(availability);
        log.info("Availability deleted successfully with ID: {}", availabilityId);
    }

    // COMMON DATE VALIDATION
    private void validateDateRange(java.time.LocalDate startDate, java.time.LocalDate endDate) {

        if (endDate.isBefore(startDate)) {
            throw new InvalidBookingException("Available To date must be after Available From date");
        }

        if (startDate.isEqual(endDate)) {
            throw new InvalidBookingException("Availability range must be at least one day");
        }
    }

}