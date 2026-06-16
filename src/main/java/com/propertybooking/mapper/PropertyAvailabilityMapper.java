package com.propertybooking.mapper;

import com.propertybooking.dto.response.PropertyAvailabilityResponseDto;
import com.propertybooking.entity.PropertyAvailability;
import org.springframework.stereotype.Component;

@Component
public class PropertyAvailabilityMapper {

    // PropertyAvailabilityEntity TO PropertyAvailabilityResponse
    public PropertyAvailabilityResponseDto toResponse(PropertyAvailability entity) {
        if (entity == null) return null;

        return PropertyAvailabilityResponseDto.builder()
                .id(entity.getId())
                .propertyId(entity.getProperty().getId())
                .availableFrom(entity.getAvailableFrom())
                .availableTo(entity.getAvailableTo())
                .build();
    }

}