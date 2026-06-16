package com.propertybooking.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewResponseDto {        // DTO for review response data

    private Long id;

    private Long propertyId;

    private Long guestId;

    private Integer rating;

    private String comment;

}