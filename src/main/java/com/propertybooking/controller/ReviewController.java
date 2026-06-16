package com.propertybooking.controller;

import com.propertybooking.dto.request.ReviewRequestDto;
import com.propertybooking.dto.response.ApiResponse;
import com.propertybooking.dto.response.ReviewResponseDto;
import com.propertybooking.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@Tag(name = "Reviews Management", description = "APIs for posting, viewing, and managing property reviews")
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    @Operation(summary = "Create review", description = "Post a review for a property after stay completion")
    public ApiResponse<ReviewResponseDto> createReview(@Valid @RequestBody ReviewRequestDto request) {

        return ApiResponse.<ReviewResponseDto>builder()
                .success(true)
                .message("Review created successfully")
                .data(reviewService.createReview(request))
                .build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get review by ID", description = "Retrieve review details by review ID")
    public ApiResponse<ReviewResponseDto> getReview(@PathVariable Long id) {

        return ApiResponse.<ReviewResponseDto>builder()
                .success(true)
                .message("Review retrieved successfully")
                .data(reviewService.getReviewById(id))
                .build();
    }

    @GetMapping
    @Operation(summary = "Get all reviews", description = "Retrieve all the reviews")
    public ApiResponse<List<ReviewResponseDto>> getAllReviews() {

        return ApiResponse.<List<ReviewResponseDto>>builder()
                .success(true)
                .message("Reviews retrieved successfully")
                .data(reviewService.getAllReviews())
                .build();
    }

    @GetMapping("/property/{propertyId}")
    @Operation(summary = "Get reviews by property ID", description = "Retrieve all reviews for a specific property")
    public ApiResponse<List<ReviewResponseDto>> getReviewsByProperty(@PathVariable Long propertyId) {

        return ApiResponse.<List<ReviewResponseDto>>builder()
                .success(true)
                .message("Property reviews retrieved successfully")
                .data(reviewService.getReviewsByProperty(propertyId))
                .build();
    }

    @GetMapping("/property/{guestId}")
    @Operation(summary = "Get reviews by guest ID", description = "Retrieve all reviews for a specific guest")
    public ApiResponse<List<ReviewResponseDto>> getReviewsByGuest(@PathVariable Long guestId) {

        return ApiResponse.<List<ReviewResponseDto>>builder()
                .success(true)
                .message("Property reviews retrieved successfully")
                .data(reviewService.getReviewsByGuest(guestId))
                .build();
    }

    @GetMapping("/property/{propertyId}/rating")
    @Operation(summary = "Get average rating", description = "Get average rating for a property")
    public ApiResponse<Double> getAverageRating(@PathVariable Long propertyId) {

        return ApiResponse.<Double>builder()
                .success(true)
                .message("Average rating retrieved successfully")
                .data(reviewService.getAverageRating(propertyId))
                .build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update review", description = "Update an existing review")
    public ApiResponse<ReviewResponseDto> updateReview(@PathVariable Long id,
                                                       @Valid @RequestBody ReviewRequestDto request) {

        return ApiResponse.<ReviewResponseDto>builder()
                .success(true)
                .message("Review updated successfully")
                .data(reviewService.updateReview(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete review", description = "Delete a review")
    public ApiResponse<String> deleteReview(@PathVariable Long id) {

        reviewService.deleteReview(id);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Review deleted successfully")
                .data("Deleted")
                .build();
    }

}