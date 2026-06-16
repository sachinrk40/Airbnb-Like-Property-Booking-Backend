package com.propertybooking.service;

import com.propertybooking.dto.request.BookingRequestDto;
import com.propertybooking.dto.response.BookingResponseDto;
import com.propertybooking.dto.response.PropertyStatsResponseDto;

import java.util.List;

public interface BookingService {

    BookingResponseDto createBooking(BookingRequestDto request);

    BookingResponseDto getBookingById(Long bookingId);

    List<BookingResponseDto> getAllBookings();

    List<BookingResponseDto> getGuestBookings(Long guestId);

    List<BookingResponseDto> getHostBookings(Long hostId);

    BookingResponseDto cancelBooking(Long bookingId);

    BookingResponseDto completeBooking(Long id);

    void deleteBooking(Long bookingId);

    PropertyStatsResponseDto getPropertyStatistics(Long propertyId);

    List<Long> getPopularPropertyIds();

}