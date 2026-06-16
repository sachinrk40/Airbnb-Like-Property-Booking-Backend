package com.propertybooking.mapper;

import com.propertybooking.dto.response.PropertyResponseDto;
import com.propertybooking.entity.Property;
import org.springframework.stereotype.Component;

@Component
public class PropertyMapper {

    // PropertyEntity TO PropertyResponse
    public PropertyResponseDto toResponse(Property entity) {
        if (entity == null) return null;

        return PropertyResponseDto.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .location(entity.getLocation())
                .pricePerNight(entity.getPricePerNight())
                .hostId(entity.getHost().getId())
                .build();
    }

}