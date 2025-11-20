package com.itx.priceservice.domain.repository;

import com.itx.priceservice.domain.entity.Price;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Repository for Price entity operations
 */
@Repository
public interface PriceRepository extends JpaRepository<Price, Long> {

    /**
     * Finds the applicable price for a product of a specific brand at a given date.
     * If multiple prices match, returns the one with the highest priority.
     *
     * @param applicationDate the date to check price applicability
     * @param productId       the product identifier
     * @param brandId         the brand identifier
     * @return Optional containing the applicable price, or empty if no price matches
     */
    @Query("SELECT p FROM Price p " +
            "WHERE p.brandId = :brandId " +
            "AND p.productId = :productId " +
            "AND p.startDate <= :applicationDate " +
            "AND p.endDate >= :applicationDate " +
            "ORDER BY p.priority DESC " +
            "LIMIT 1")
    Optional<Price> findApplicablePrice(
            @Param("applicationDate") LocalDateTime applicationDate,
            @Param("productId") Long productId,
            @Param("brandId") Long brandId
    );
}
