package com.propertybooking.mapper;

import com.propertybooking.dto.response.ReviewResponseDto;
import com.propertybooking.entity.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    // ReviewEntity TO ReviewResponse
    public ReviewResponseDto toResponse(Review entity) {
        if (entity == null) return null;

        return ReviewResponseDto.builder()
                .id(entity.getId())
                .propertyId(entity.getProperty().getId())
                .guestId(entity.getGuest().getId())
                .rating(entity.getRating())
                .comment(entity.getComment())
                .build();
    }

}