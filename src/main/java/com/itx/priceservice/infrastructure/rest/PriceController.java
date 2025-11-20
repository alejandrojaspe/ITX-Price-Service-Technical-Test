package com.itx.priceservice.infrastructure.rest;

import com.itx.priceservice.application.dto.PriceResponse;
import com.itx.priceservice.application.service.PriceService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * REST Controller for price queries
 */
@RestController
@RequestMapping("/api/v1/prices")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Price", description = "Price query API")
public class PriceController {

    private final PriceService priceService;

    /**
     * Retrieves the applicable price for a product of a specific brand at a given date.
     *
     * @param applicationDate the date to check price applicability (ISO format: yyyy-MM-dd'T'HH:mm:ss)
     * @param productId       the product identifier
     * @param brandId         the brand identifier
     * @return ResponseEntity with the applicable price information
     */
    @GetMapping
    public ResponseEntity<PriceResponse> getApplicablePrice(
            @Parameter(description = "Application date (ISO format: yyyy-MM-dd'T'HH:mm:ss)", example = "2020-06-14T10:00:00", required = true)
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime applicationDate,

            @Parameter(description = "Product identifier", example = "35455", required = true)
            @RequestParam
            Long productId,

            @Parameter(description = "Brand identifier", example = "1", required = true)
            @RequestParam
            Long brandId
    ) {
        log.info("GET /api/v1/prices - applicationDate={}, productId={}, brandId={}",
                applicationDate, productId, brandId);

        PriceResponse response = priceService.getApplicablePrice(applicationDate, productId, brandId);

        return ResponseEntity.ok(response);
    }
}
