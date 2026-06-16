package com.propertybooking.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyResponseDto {      // DTO for property response data

    private Long id;
    private String title;
    private String description;
    private String location;
    private BigDecimal pricePerNight;
    private Long hostId;

}