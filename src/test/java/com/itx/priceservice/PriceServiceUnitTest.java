package com.itx.priceservice;

import com.itx.priceservice.application.dto.PriceResponse;
import com.itx.priceservice.application.service.PriceService;
import com.itx.priceservice.domain.entity.Price;
import com.itx.priceservice.domain.repository.PriceRepository;
import com.itx.priceservice.infrastructure.exception.PriceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

/**
 * Unit tests for PriceService
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Price Service Unit Tests")
class PriceServiceUnitTest {

    @Mock
    private PriceRepository priceRepository;

    @InjectMocks
    private PriceService priceService;

    private Price testPrice;
    private LocalDateTime testDate;

    @BeforeEach
    void setUp() {
        testDate = LocalDateTime.of(2020, 6, 14, 10, 0);
        testPrice = Price.builder()
                .id(1L)
                .brandId(1L)
                .productId(35455L)
                .priceList(1L)
                .startDate(LocalDateTime.of(2020, 6, 14, 0, 0))
                .endDate(LocalDateTime.of(2020, 12, 31, 23, 59, 59))
                .priority(0)
                .price(new BigDecimal("35.50"))
                .currency("EUR")
                .build();
    }

    @Test
    @DisplayName("Should return price when found")
    void shouldReturnPriceWhenFound() {
        // Given
        when(priceRepository.findApplicablePrice(any(), eq(35455L), eq(1L)))
                .thenReturn(Optional.of(testPrice));

        // When
        PriceResponse response = priceService.getApplicablePrice(testDate, 35455L, 1L);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getProductId()).isEqualTo(35455L);
        assertThat(response.getBrandId()).isEqualTo(1L);
        assertThat(response.getPriceList()).isEqualTo(1L);
        assertThat(response.getPrice()).isEqualByComparingTo(new BigDecimal("35.50"));
        assertThat(response.getCurrency()).isEqualTo("EUR");
    }

    @Test
    @DisplayName("Should throw PriceNotFoundException when price not found")
    void shouldThrowExceptionWhenPriceNotFound() {
        // Given
        when(priceRepository.findApplicablePrice(any(), eq(99999L), eq(1L)))
                .thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> priceService.getApplicablePrice(testDate, 99999L, 1L))
                .isInstanceOf(PriceNotFoundException.class)
                .hasMessageContaining("No applicable price found");
    }

    @Test
    @DisplayName("Should correctly map Price entity to PriceResponse DTO")
    void shouldCorrectlyMapEntityToDTO() {
        // Given
        when(priceRepository.findApplicablePrice(any(), eq(35455L), eq(1L)))
                .thenReturn(Optional.of(testPrice));

        // When
        PriceResponse response = priceService.getApplicablePrice(testDate, 35455L, 1L);

        // Then
        assertThat(response.getProductId()).isEqualTo(testPrice.getProductId());
        assertThat(response.getBrandId()).isEqualTo(testPrice.getBrandId());
        assertThat(response.getPriceList()).isEqualTo(testPrice.getPriceList());
        assertThat(response.getStartDate()).isEqualTo(testPrice.getStartDate());
        assertThat(response.getEndDate()).isEqualTo(testPrice.getEndDate());
        assertThat(response.getPrice()).isEqualByComparingTo(testPrice.getPrice());
        assertThat(response.getCurrency()).isEqualTo(testPrice.getCurrency());
    }
}
