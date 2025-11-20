package com.itx.priceservice.application.service;

import com.itx.priceservice.application.dto.PriceResponse;
import com.itx.priceservice.domain.entity.Price;
import com.itx.priceservice.domain.repository.PriceRepository;
import com.itx.priceservice.infrastructure.exception.PriceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Service for price query operations
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PriceService {

    private final PriceRepository priceRepository;

    /**
     * Retrieves the applicable price for a product of a specific brand at a given date.
     *
     * @param applicationDate the date to check price applicability
     * @param productId       the product identifier
     * @param brandId         the brand identifier
     * @return PriceResponse with the applicable price information
     * @throws PriceNotFoundException if no applicable price is found
     */
    @Transactional(readOnly = true)
    public PriceResponse getApplicablePrice(LocalDateTime applicationDate, Long productId, Long brandId) {
        log.info("Searching for applicable price - Date: {}, ProductId: {}, BrandId: {}",
                applicationDate, productId, brandId);

        Price price = priceRepository.findApplicablePrice(applicationDate, productId, brandId)
                .orElseThrow(() -> {
                    log.warn("No applicable price found - Date: {}, ProductId: {}, BrandId: {}",
                            applicationDate, productId, brandId);
                    return new PriceNotFoundException(
                            String.format("No applicable price found for productId=%d, brandId=%d at %s",
                                    productId, brandId, applicationDate)
                    );
                });

        log.info("Applicable price found - PriceList: {}, Price: {}, Priority: {}",
                price.getPriceList(), price.getPrice(), price.getPriority());

        return mapToResponse(price);
    }

    /**
     * Maps Price entity to PriceResponse DTO
     *
     * @param price the price entity
     * @return the price response DTO
     */
    private PriceResponse mapToResponse(Price price) {
        return PriceResponse.builder()
                .productId(price.getProductId())
                .brandId(price.getBrandId())
                .priceList(price.getPriceList())
                .startDate(price.getStartDate())
                .endDate(price.getEndDate())
                .price(price.getPrice())
                .currency(price.getCurrency())
                .build();
    }
}
