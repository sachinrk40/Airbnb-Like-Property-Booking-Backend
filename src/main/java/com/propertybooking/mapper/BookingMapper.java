package com.propertybooking.mapper;

import com.propertybooking.dto.response.BookingResponseDto;
import com.propertybooking.entity.Booking;
import org.springframework.stereotype.Component;

@Component
public class BookingMapper {

    // BookingEntity TO BookingResponse
    public BookingResponseDto toResponse(Booking entity) {
        if (entity == null) return null;

        return BookingResponseDto.builder()
                .id(entity.getId())
                .propertyId(entity.getProperty().getId())
                .guestId(entity.getGuest().getId())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .totalPrice(entity.getTotalPrice())
                .status(entity.getStatus())
                .build();
    }

}