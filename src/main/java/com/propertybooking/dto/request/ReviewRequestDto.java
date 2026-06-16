package com.propertybooking.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewRequestDto {     // DTO for review creation requests

    @NotNull(message = "Property ID is required")
    private Long propertyId;

    @NotNull(message = "Guest ID required")
    private Long guestId;

    @NotNull(message = "Rating is required")
    @Min(value = 1, message = "Rating must be between 1 and 5")
    @Max(value = 5, message = "Rating must be between 1 and 5")
    private Integer rating;

    @NotBlank(message = "Comment is required")
    @Size(min = 10, max = 5000, message = "Comment must be between 10 and 5000 characters")
    private String comment;

}