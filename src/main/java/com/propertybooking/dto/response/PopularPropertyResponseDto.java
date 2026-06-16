package com.propertybooking.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PopularPropertyResponseDto {       // DTO for popular property response data

    private Long propertyId;

    private String title;

    private String location;

    private Double averageRating;

    private Long bookingCount;

}
