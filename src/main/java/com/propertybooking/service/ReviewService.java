package com.propertybooking.service;

import com.propertybooking.dto.request.ReviewRequestDto;
import com.propertybooking.dto.response.ReviewResponseDto;

import java.util.List;

public interface ReviewService {

    ReviewResponseDto createReview(ReviewRequestDto request);

    ReviewResponseDto getReviewById(Long reviewId);

    List<ReviewResponseDto> getAllReviews();

    List<ReviewResponseDto> getReviewsByProperty(Long propertyId);

    List<ReviewResponseDto> getReviewsByGuest(Long guestId);

    Double getAverageRating(Long propertyId);

    ReviewResponseDto updateReview(Long reviewId, ReviewRequestDto request);

    void deleteReview(Long reviewId);

}