package com.propertybooking.repository;

import com.propertybooking.entity.Booking;
import com.propertybooking.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByGuestId(Long guestId);

    List<Booking> findByPropertyId(Long propertyId);

    List<Booking> findByStatus(BookingStatus status);

    /*
     * OVERLAPPING BOOKING VALIDATION
     * Example:
     * Existing Booking: 10 Jun - 15 Jun
     * New Booking: 12 Jun - 14 Jun
     * => Conflict
     */
    @Query("""
            SELECT b
            FROM Booking b
            WHERE b.property.id = :propertyId
            AND b.status IN ('CONFIRMED','REQUESTED')
            AND b.startDate <= :endDate
            AND b.endDate >= :startDate
            """)
    List<Booking> findOverlappingBookings(@Param("propertyId") Long propertyId,
                                          @Param("startDate") LocalDate startDate,
                                          @Param("endDate") LocalDate endDate);

    // Guest Booking History
    @Query("""
            SELECT b
            FROM Booking b
            WHERE b.guest.id = :guestId
            ORDER BY b.startDate DESC
            """)
    List<Booking> getBookingHistory(@Param("guestId") Long guestId);

    // Host Property Bookings
    @Query("""
            SELECT b
            FROM Booking b
            WHERE b.property.host.id = :hostId
            ORDER BY b.startDate DESC
            """)
    List<Booking> getHostBookings(@Param("hostId") Long hostId);

    // Total Bookings
    @Query("""
            SELECT COUNT(b)
            FROM Booking b
            WHERE b.property.id = :propertyId
            """)
    Long countBookingsByProperty(@Param("propertyId") Long propertyId);

    // Confirmed Bookings
    @Query("""
            SELECT COUNT(b)
            FROM Booking b
            WHERE b.property.id = :propertyId
            AND b.status='CONFIRMED'
            """)
    Long countConfirmedBookings(@Param("propertyId") Long propertyId);

    // Cancelled Bookings
    @Query("""
            SELECT COUNT(b)
            FROM Booking b
            WHERE b.property.id = :propertyId
            AND b.status='CANCELLED'
            """)
    Long countCancelledBookings(@Param("propertyId") Long propertyId);

    // Total Revenue
    @Query("""
            SELECT COALESCE(SUM(b.totalPrice),0)
            FROM Booking b
            WHERE b.property.id = :propertyId
            AND b.status='CONFIRMED'
            """)
    BigDecimal calculateRevenue(@Param("propertyId") Long propertyId);

    // Popular Properties
    @Query("""
            SELECT b.property.id
            FROM Booking b
            WHERE b.status='CONFIRMED'
            GROUP BY b.property.id
            ORDER BY COUNT(b.id) DESC
            """)
    List<Long> findPopularPropertyIds();

}