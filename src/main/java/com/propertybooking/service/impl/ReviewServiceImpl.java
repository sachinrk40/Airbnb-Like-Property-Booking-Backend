package com.propertybooking.service.impl;

import com.propertybooking.dto.request.ReviewRequestDto;
import com.propertybooking.dto.response.ReviewResponseDto;
import com.propertybooking.entity.Booking;
import com.propertybooking.entity.Property;
import com.propertybooking.entity.Review;
import com.propertybooking.entity.User;
import com.propertybooking.enums.BookingStatus;
import com.propertybooking.enums.UserRole;
import com.propertybooking.exception.DuplicateResourceException;
import com.propertybooking.exception.ResourceNotFoundException;
import com.propertybooking.exception.ReviewNotAllowedException;
import com.propertybooking.mapper.ReviewMapper;
import com.propertybooking.repository.BookingRepository;
import com.propertybooking.repository.PropertyRepository;
import com.propertybooking.repository.ReviewRepository;
import com.propertybooking.repository.UserRepository;
import com.propertybooking.service.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final ReviewMapper reviewMapper;

    // CREATE REVIEW
    @Override
    public ReviewResponseDto createReview(ReviewRequestDto request) {
        log.info("Creating review for property ID: {}", request.getPropertyId());

        Property property = propertyRepository.findById(request.getPropertyId())
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with ID: "
                        + request.getPropertyId()));

        User guest = userRepository.findById(request.getGuestId())
                .orElseThrow(() -> new ResourceNotFoundException("Guest not found with ID: "
                        + request.getGuestId()));

        // Only guests can review
        if (guest.getRole() != UserRole.GUEST) {
            throw new ReviewNotAllowedException("Only guests can submit reviews");
        }

        // Duplicate Review Validation
        boolean reviewExists = reviewRepository.existsByPropertyIdAndGuestId(property.getId(), guest.getId());

        if (reviewExists) {
            throw new DuplicateResourceException("You already reviewed this property");
        }

        // Guest must have completed stay
        List<Booking> bookings = bookingRepository.findByGuestId(guest.getId());

        boolean completedStay = bookings.stream()
                .anyMatch(booking -> booking.getProperty().getId().equals(property.getId())
                        && booking.getStatus() == BookingStatus.COMPLETED);

        if (!completedStay) {
            throw new ReviewNotAllowedException("Review allowed only after completed stay");
        }

        Review review = Review.builder()
                .property(property)
                .guest(guest)
                .rating(request.getRating())
                .comment(request.getComment())
                .build();

        Review savedReview = reviewRepository.save(review);

        log.info("Review created successfully with ID: {}", savedReview.getId());
        return reviewMapper.toResponse(savedReview);
    }

    // GET REVIEW BY ID
    @Override
    @Transactional(readOnly = true)
    public ReviewResponseDto getReviewById(Long reviewId) {
        log.info("Fetching review with ID: {}", reviewId);

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with id : "
                        + reviewId));

        return reviewMapper.toResponse(review);
    }

    // GET ALL REVIEWS
    @Override
    @Transactional(readOnly = true)
    public List<ReviewResponseDto> getAllReviews() {
        log.info("Fetching all reviews");

        return reviewRepository.findAll()
                .stream()
                .map(reviewMapper::toResponse)
                .toList();
    }

    // PROPERTY REVIEWS
    @Override
    @Transactional(readOnly = true)
    public List<ReviewResponseDto> getReviewsByProperty(Long propertyId) {
        log.info("Fetching all reviews for property ID: {}", propertyId);

        propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with ID: "
                        + propertyId));

        return reviewRepository.getPropertyReviews(propertyId)
                .stream()
                .map(reviewMapper::toResponse)
                .toList();
    }

    // GUEST REVIEWS
    @Override
    @Transactional(readOnly = true)
    public List<ReviewResponseDto> getReviewsByGuest(Long guestId) {
        log.info("Fetching all reviews for guest ID: {}", guestId);

        userRepository.findById(guestId)
                .orElseThrow(() -> new ResourceNotFoundException("Guest not found with ID: "
                        + guestId));

        return reviewRepository.findByGuestId(guestId)
                .stream()
                .map(reviewMapper::toResponse)
                .toList();
    }

    // AVERAGE PROPERTY RATING
    @Override
    @Transactional(readOnly = true)
    public Double getAverageRating(Long propertyId) {
        log.info("Fetching average review for property ID: {}", propertyId);

        propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with ID: "
                        + propertyId));

        Double rating = reviewRepository.getAverageRating(propertyId);

        return rating == null ? 0.0 : rating;
    }

    // UPDATE REVIEW
    @Override
    public ReviewResponseDto updateReview(Long reviewId, ReviewRequestDto request) {
        log.info("Updating review with ID: {}", reviewId);

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with ID: "
                        + reviewId));

        review.setRating(request.getRating());
        review.setComment(request.getComment());

        Review updatedReview = reviewRepository.save(review);

        log.info("Review updated successfully with ID: {}", reviewId);
        return reviewMapper.toResponse(updatedReview);
    }

    // DELETE REVIEW
    @Override
    public void deleteReview(Long reviewId) {
        log.info("Deleting review with ID: {}", reviewId);

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with ID: "
                        + reviewId));

        reviewRepository.delete(review);

        log.info("Review deleted successfully with ID: {}", reviewId);
    }

}