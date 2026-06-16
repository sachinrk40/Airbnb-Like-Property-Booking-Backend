package com.propertybooking.repository;

import com.propertybooking.entity.Property;
import com.propertybooking.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {

    List<Property> findByHost(User host);

    Page<Property> findByLocationContainingIgnoreCase(String location, Pageable pageable);

    Page<Property> findByPricePerNightBetween(BigDecimal minPrice,
                                              BigDecimal maxPrice,
                                              Pageable pageable);

    @Query("""
            SELECT p
            FROM Property p
            WHERE LOWER(p.location)
            LIKE LOWER(CONCAT('%',:location,'%'))
            AND p.pricePerNight BETWEEN :minPrice AND :maxPrice
            """)
    Page<Property> searchProperties(@Param("location") String location,
                                    @Param("minPrice") BigDecimal minPrice,
                                    @Param("maxPrice") BigDecimal maxPrice,
                                    Pageable pageable);

    @Query("""
            SELECT p
            FROM Property p
            WHERE p.host.id = :hostId
            """)
    List<Property> findPropertiesByHost(@Param("hostId") Long hostId);

}