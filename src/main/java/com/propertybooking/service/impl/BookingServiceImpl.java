package com.propertybooking.service.impl;

import com.propertybooking.dto.request.BookingRequestDto;
import com.propertybooking.dto.response.BookingResponseDto;
import com.propertybooking.dto.response.PropertyStatsResponseDto;
import com.propertybooking.entity.Booking;
import com.propertybooking.entity.Property;
import com.propertybooking.entity.PropertyAvailability;
import com.propertybooking.entity.User;
import com.propertybooking.enums.BookingStatus;
import com.propertybooking.enums.UserRole;
import com.propertybooking.exception.BookingConflictException;
import com.propertybooking.exception.InvalidBookingException;
import com.propertybooking.exception.ResourceNotFoundException;
import com.propertybooking.mapper.BookingMapper;
import com.propertybooking.repository.*;
import com.propertybooking.service.BookingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final PropertyRepository propertyRepository;
    private final PropertyAvailabilityRepository availabilityRepository;
    private final UserRepository userRepository;
    private final ReviewRepository reviewRepository;
    private final BookingMapper bookingMapper;

    // CREATE BOOKING
    @Override
    public BookingResponseDto createBooking(BookingRequestDto request) {
        log.info("Creating booking for property ID: {}", request.getPropertyId());

        Property property = propertyRepository.findById(request.getPropertyId())
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with ID: "
                        + request.getPropertyId()));

        User guest = userRepository.findById(request.getGuestId())
                .orElseThrow(() -> new ResourceNotFoundException("Guest not found with ID: "
                        + request.getGuestId()));

        // Guest Validation
        if (guest.getRole() != UserRole.GUEST) {
            throw new InvalidBookingException("Only guests can create bookings");
        }

        // Host cannot book own property
        if (property.getHost().getId().equals(guest.getId())) {
            throw new InvalidBookingException("Host cannot book own property");
        }

        // Date Validation
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new InvalidBookingException("End date must be after start date");
        }

        // Availability Validation
        List<PropertyAvailability> availabilityList = availabilityRepository.checkAvailabilityRange(
                property.getId(),
                request.getStartDate(),
                request.getEndDate());

        if (availabilityList.isEmpty()) {
            throw new InvalidBookingException("Property not available for selected dates");
        }

        // Overlap Validation
        List<Booking> overlaps = bookingRepository.findOverlappingBookings(
                property.getId(),
                request.getStartDate(),
                request.getEndDate());

        if (!overlaps.isEmpty()) {
            throw new BookingConflictException("Property already booked for selected dates");
        }

        // Calculate Total Price
        long nights = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate());

        if (nights <= 0) {
            throw new InvalidBookingException("Booking must be at least one night");
        }

        BigDecimal totalPrice = property.getPricePerNight().multiply(BigDecimal.valueOf(nights));

        // Create Booking
        Booking booking = Booking.builder()
                .property(property)
                .guest(guest)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .totalPrice(totalPrice)
                .status(BookingStatus.CONFIRMED)
                .build();

        Booking savedBooking = bookingRepository.save(booking);

        log.info("Booking created successfully with ID: {}", savedBooking.getId());
        return bookingMapper.toResponse(savedBooking);
    }

    // GET BOOKING BY ID
    @Override
    @Transactional(readOnly = true)
    public BookingResponseDto getBookingById(Long bookingId) {
        log.info("Fetching booking with ID: {}", bookingId);

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: "
                        + bookingId));

        return bookingMapper.toResponse(booking);
    }

    // GET ALL BOOKINGS
    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDto> getAllBookings() {
        log.info("Fetching all bookings");

        return bookingRepository.findAll()
                .stream()
                .map(bookingMapper::toResponse)
                .toList();
    }

    // GUEST BOOKING HISTORY
    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDto> getGuestBookings(Long guestId) {
        log.info("Fetching guest bookings for guest with ID: {}", guestId);

        userRepository.findById(guestId)
                .orElseThrow(() -> new ResourceNotFoundException("Guest not found with ID: " + guestId));

        return bookingRepository.getBookingHistory(guestId)
                .stream()
                .map(bookingMapper::toResponse)
                .toList();
    }

    // HOST BOOKINGS
    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDto> getHostBookings(Long hostId) {
        log.info("Fetching host bookings for host with ID: {}", hostId);

        userRepository.findById(hostId)
                .orElseThrow(() -> new ResourceNotFoundException("Host not found with ID: " + hostId));

        return bookingRepository.getHostBookings(hostId)
                .stream()
                .map(bookingMapper::toResponse)
                .toList();
    }

    // CANCEL BOOKING
    @Override
    public BookingResponseDto cancelBooking(Long bookingId) {
        log.info("Cancelling booking with ID: {}", bookingId);

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: "
                        + bookingId));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new InvalidBookingException("Booking already cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED);

        Booking updatedBooking = bookingRepository.save(booking);

        log.info("Booking cancelled with ID: {}", bookingId);
        return bookingMapper.toResponse(updatedBooking);
    }

    // COMPLETE BOOKING
    @Override
    public BookingResponseDto completeBooking(Long id) {
        log.info("Completing booking with ID: {}", id);

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID:" + id));

        // Optional validation
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalStateException("Cancelled booking cannot be completed");
        }

        if (booking.getStatus() == BookingStatus.COMPLETED) {
            throw new IllegalStateException("Booking is already completed");
        }

        booking.setStatus(BookingStatus.COMPLETED);

        Booking savedBooking = bookingRepository.save(booking);

        log.info("Booking completed with ID: {}", id);
        return bookingMapper.toResponse(savedBooking);
    }

    // DELETE BOOKING
    @Override
    public void deleteBooking(Long bookingId) {
        log.info("Deleting booking with ID: {}", bookingId);

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: "
                        + bookingId));

        bookingRepository.delete(booking);
        log.info("Booking deleted. Id={}", bookingId);
    }

    // PROPERTY STATISTICS
    @Override
    @Transactional(readOnly = true)
    public PropertyStatsResponseDto getPropertyStatistics(Long propertyId) {
        log.info("Fetching property stats for property with ID: {}", propertyId);

        propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with ID: "
                        + propertyId));

        Long totalBookings = bookingRepository.countBookingsByProperty(propertyId);

        Long confirmedBookings = bookingRepository.countConfirmedBookings(propertyId);

        Long cancelledBookings = bookingRepository.countCancelledBookings(propertyId);

        BigDecimal revenue = bookingRepository.calculateRevenue(propertyId);

        Double averageRating = reviewRepository.getAverageRating(propertyId);

        return PropertyStatsResponseDto.builder()
                .propertyId(propertyId)
                .totalBookings(totalBookings)
                .confirmedBookings(confirmedBookings)
                .cancelledBookings(cancelledBookings)
                .averageRating(averageRating == null ? 0.0 : averageRating)
                .totalRevenue(revenue)
                .build();
    }

    // POPULAR PROPERTIES
    @Override
    @Transactional(readOnly = true)
    public List<Long> getPopularPropertyIds() {
        log.info("Fetching popular property IDs");

        return bookingRepository.findPopularPropertyIds();
    }

}