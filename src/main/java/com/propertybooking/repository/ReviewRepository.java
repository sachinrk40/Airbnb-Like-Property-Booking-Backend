package com.propertybooking.repository;

import com.propertybooking.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByPropertyId(Long propertyId);

    List<Review> findByGuestId(Long guestId);

    // Average Rating
    @Query("""
            SELECT AVG(r.rating)
            FROM Review r
            WHERE r.property.id = :propertyId
            """)
    Double getAverageRating(@Param("propertyId") Long propertyId);

    // Rating Count
    @Query("""
            SELECT COUNT(r)
            FROM Review r
            WHERE r.property.id = :propertyId
            """)
    Long countReviews(@Param("propertyId") Long propertyId);

    // Property Reviews
    @Query("""
            SELECT r
            FROM Review r
            WHERE r.property.id = :propertyId
            ORDER BY r.createdAt DESC
            """)
    List<Review> getPropertyReviews(@Param("propertyId") Long propertyId);

    // Top Rated Properties
    @Query("""
            SELECT r.property.id
            FROM Review r
            GROUP BY r.property.id
            HAVING AVG(r.rating) >= :rating
            ORDER BY AVG(r.rating) DESC
            """)
    List<Long> findTopRatedProperties(@Param("rating") Double rating);

    // Check if guest already reviewed
    boolean existsByPropertyIdAndGuestId(Long propertyId, Long guestId);

}