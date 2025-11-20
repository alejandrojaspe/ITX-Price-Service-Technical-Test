package com.itx.priceservice.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Price entity representing the final price (PVP) and applicable rate
 * for a product of a brand within a specific date range.
 */
@Entity
@Table(name = "PRICES")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Price {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Foreign key of the brand chain (e.g., 1 = ZARA)
     */
    @Column(name = "BRAND_ID", nullable = false)
    private Long brandId;

    /**
     * Start date when the price rate applies
     */
    @Column(name = "START_DATE", nullable = false)
    private LocalDateTime startDate;

    /**
     * End date when the price rate applies
     */
    @Column(name = "END_DATE", nullable = false)
    private LocalDateTime endDate;

    /**
     * Price list identifier
     */
    @Column(name = "PRICE_LIST", nullable = false)
    private Long priceList;

    /**
     * Product identifier code
     */
    @Column(name = "PRODUCT_ID", nullable = false)
    private Long productId;

    /**
     * Priority for price application disambiguation.
     * If two rates coincide in a date range, the one with higher priority applies.
     */
    @Column(name = "PRIORITY", nullable = false)
    private Integer priority;

    /**
     * Final sale price
     */
    @Column(name = "PRICE", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    /**
     * Currency ISO code
     */
    @Column(name = "CURR", nullable = false, length = 3)
    private String currency;
}
