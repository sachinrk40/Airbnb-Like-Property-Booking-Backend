package com.propertybooking.service.impl;

import com.propertybooking.dto.request.PropertyRequestDto;
import com.propertybooking.dto.response.PopularPropertyResponseDto;
import com.propertybooking.dto.response.PropertyResponseDto;
import com.propertybooking.entity.Property;
import com.propertybooking.entity.User;
import com.propertybooking.enums.UserRole;
import com.propertybooking.exception.InvalidBookingException;
import com.propertybooking.exception.ResourceNotFoundException;
import com.propertybooking.mapper.PropertyMapper;
import com.propertybooking.repository.BookingRepository;
import com.propertybooking.repository.PropertyRepository;
import com.propertybooking.repository.ReviewRepository;
import com.propertybooking.repository.UserRepository;
import com.propertybooking.service.PropertyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    private final ReviewRepository reviewRepository;
    private final BookingRepository bookingRepository;
    private final PropertyMapper propertyMapper;

    // CREATE PROPERTY
    @Override
    public PropertyResponseDto createProperty(PropertyRequestDto request) {
        log.info("Creating property request: {}", request);

        User host = userRepository.findById(request.getHostId())
                .orElseThrow(() -> new ResourceNotFoundException("Host not found with ID: "
                        + request.getHostId()));

        if (host.getRole() != UserRole.HOST) {
            log.info("User {} is not a host", host.getId());
            throw new InvalidBookingException("Only HOST can create property");
        }

        Property property = Property.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .pricePerNight(request.getPricePerNight())
                .host(host)
                .build();

        Property saved = propertyRepository.save(property);

        log.info("Property created: {}", saved.getId());
        return propertyMapper.toResponse(saved);
    }

    // GET PROPERTY BY ID
    @Override
    @Transactional(readOnly = true)
    public PropertyResponseDto getPropertyById(Long propertyId) {
        log.info("Getting property by ID: {}", propertyId);

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with ID: "
                        + propertyId));

        return propertyMapper.toResponse(property);
    }

    // GET HOST PROPERTIES BY HOST ID
    @Override
    @Transactional(readOnly = true)
    public List<PropertyResponseDto> getPropertiesByHost(Long hostId) {
        log.info("Getting all properties by host ID: {}", hostId);

        userRepository.findById(hostId)
                .orElseThrow(() -> new ResourceNotFoundException("Host not found with ID: " + hostId));

        return propertyRepository.findPropertiesByHost(hostId)
                .stream()
                .map(propertyMapper::toResponse)
                .toList();
    }

    // GET ALL PROPERTIES
    @Override
    @Transactional(readOnly = true)
    public List<PropertyResponseDto> getAllProperties() {
        log.info("Getting all properties");

        return propertyRepository.findAll()
                .stream()
                .map(propertyMapper::toResponse)
                .toList();
    }

    // SEARCH LOCATION
    @Override
    @Transactional(readOnly = true)
    public Page<PropertyResponseDto> searchByLocation(String location, int page, int size) {
        log.info("Searching all properties by location: {}", location);

        Pageable pageable = PageRequest.of(page, size);

        return propertyRepository.findByLocationContainingIgnoreCase(location, pageable)
                .map(propertyMapper::toResponse);
    }

    // FILTER PRICE
    @Override
    @Transactional(readOnly = true)
    public Page<PropertyResponseDto> filterByPriceRange(BigDecimal minPrice, BigDecimal maxPrice,
                                                        int page, int size) {
        log.info("Searching properties by price range: {} - {}", minPrice, maxPrice);

        Pageable pageable = PageRequest.of(page, size);

        return propertyRepository.findByPricePerNightBetween(minPrice, maxPrice, pageable)
                .map(propertyMapper::toResponse);
    }

    // SEARCH BY LOCATION + PRICE FILTER
    @Override
    @Transactional(readOnly = true)
    public Page<PropertyResponseDto> searchProperties(String location, BigDecimal minPrice,
                                                      BigDecimal maxPrice, int page, int size) {
        log.info("Searching properties by location: {} and price range: {} - {}",
                location, minPrice, maxPrice);

        Pageable pageable = PageRequest.of(page, size);

        return propertyRepository.searchProperties(location, minPrice, maxPrice, pageable)
                .map(propertyMapper::toResponse);
    }

    // POPULAR PROPERTIES
    @Override
    @Transactional(readOnly = true)
    public List<PopularPropertyResponseDto> getPopularProperties() {
        log.info("Getting all popular properties");

        List<Long> propertyIds = bookingRepository.findPopularPropertyIds();

        List<PopularPropertyResponseDto> response = new ArrayList<>();

        for (Long propertyId : propertyIds) {

            Property property = propertyRepository.findById(propertyId).orElse(null);

            if (property == null) {
                continue;
            }

            Double avgRating = reviewRepository.getAverageRating(propertyId);
            Long bookingCount = bookingRepository.countConfirmedBookings(propertyId);

            response.add(PopularPropertyResponseDto.builder()
                    .propertyId(property.getId())
                    .title(property.getTitle())
                    .location(property.getLocation())
                    .averageRating(avgRating == null ? 0.0 : avgRating)
                    .bookingCount(bookingCount)
                    .build());
        }

        return response;
    }

    // UPDATE PROPERTY
    @Override
    public PropertyResponseDto updateProperty(Long propertyId, PropertyRequestDto request) {
        log.info("Updating property with ID: {}", propertyId);

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id : "
                        + propertyId));

        property.setTitle(request.getTitle());
        property.setDescription(request.getDescription());
        property.setLocation(request.getLocation());
        property.setPricePerNight(request.getPricePerNight());

        Property updatedProperty = propertyRepository.save(property);

        log.info("Property updated successfully with ID: {}", propertyId);
        return propertyMapper.toResponse(updatedProperty);
    }

    // DELETE PROPERTY
    @Override
    public void deleteProperty(Long propertyId) {
        log.info("Deleting property with ID: {}", propertyId);

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id : "
                        + propertyId));

        propertyRepository.delete(property);
        log.info("Property deleted successfully with ID: {}", propertyId);
    }

}