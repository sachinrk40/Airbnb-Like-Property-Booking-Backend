package com.propertybooking.controller;

import com.propertybooking.dto.request.BookingRequestDto;
import com.propertybooking.dto.response.ApiResponse;
import com.propertybooking.dto.response.BookingResponseDto;
import com.propertybooking.dto.response.PropertyStatsResponseDto;
import com.propertybooking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@Tag(name = "Booking Management", description = "APIs for creating, managing property bookings")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @Operation(summary = "Create booking", description = "Create a new booking")
    public ApiResponse<BookingResponseDto> createBooking(@Valid @RequestBody BookingRequestDto request) {

        return ApiResponse.<BookingResponseDto>builder()
                .success(true)
                .message("Booking created successfully")
                .data(bookingService.createBooking(request))
                .build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get booking by ID", description = "Retrieve booking details by booking ID")
    public ApiResponse<BookingResponseDto> getBooking(@PathVariable Long id) {

        return ApiResponse.<BookingResponseDto>builder()
                .success(true)
                .message("Booking retrieved successfully")
                .data(bookingService.getBookingById(id))
                .build();
    }

    @GetMapping
    @Operation(summary = "Get all bookings", description = "Retrieve all bookings")
    public ApiResponse<List<BookingResponseDto>> getAllBookings() {

        return ApiResponse.<List<BookingResponseDto>>builder()
                .success(true)
                .message("Bookings retrieved successfully")
                .data(bookingService.getAllBookings())
                .build();
    }

    @GetMapping("/guest/{guestId}")
    @Operation(summary = "Get guest booking history", description = "Retrieve all bookings for a specific guest")
    public ApiResponse<List<BookingResponseDto>> getGuestBookings(@PathVariable Long guestId) {

        return ApiResponse.<List<BookingResponseDto>>builder()
                .success(true)
                .message("Guest bookings retrieved successfully")
                .data(bookingService.getGuestBookings(guestId))
                .build();
    }

    @GetMapping("/host/{hostId}")
    @Operation(summary = "Get host property bookings", description = "Retrieve all bookings for a specific property")
    public ApiResponse<List<BookingResponseDto>> getHostBookings(@PathVariable Long hostId) {

        return ApiResponse.<List<BookingResponseDto>>builder()
                .success(true)
                .message("Host bookings retrieved successfully")
                .data(bookingService.getHostBookings(hostId))
                .build();
    }

    @PutMapping("/{id}/cancel")
    @Operation(summary = "Cancel booking", description = "Cancel an existing booking")
    public ApiResponse<BookingResponseDto> cancelBooking(@PathVariable Long id) {

        return ApiResponse.<BookingResponseDto>builder()
                .success(true)
                .message("Booking cancelled successfully")
                .data(bookingService.cancelBooking(id))
                .build();
    }

    @PutMapping("/{id}/complete")
    @Operation(summary = "Complete Booking", description = "Changes booking status to COMPLETED")
    public ApiResponse<BookingResponseDto> completeBooking(@PathVariable Long id) {

        return ApiResponse.<BookingResponseDto>builder()
                .success(true)
                .message("Booking completed successfully")
                .data(bookingService.completeBooking(id))
                .build();
    }

    @DeleteMapping("/{bookingId}")
    @Operation(summary = "Delete booking", description = "Delete the booking by ID")
    public ApiResponse<String> deleteBooking(@PathVariable Long bookingId) {

        bookingService.deleteBooking(bookingId);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Booking deleted successfully")
                .data("Deleted")
                .build();
    }

    @GetMapping("/stats/{propertyId}")
    @Operation(summary = "Get Property Stats", description = "Get the property statistics by property ID")
    public ApiResponse<PropertyStatsResponseDto> getPropertyStats(@PathVariable Long propertyId) {

        return ApiResponse.<PropertyStatsResponseDto>builder()
                .success(true)
                .message("Statistics retrieved successfully")
                .data(bookingService.getPropertyStatistics(propertyId))
                .build();
    }

    @GetMapping("/popular")
    @Operation(summary = "Get popular property", description = "Retrieve popular properties")
    public ApiResponse<List<Long>> getPopularPropertyIds() {

        return ApiResponse.<List<Long>>builder()
                .success(true)
                .message("Retrieved popular property IDs successfully")
                .data(bookingService.getPopularPropertyIds())
                .build();
    }

}