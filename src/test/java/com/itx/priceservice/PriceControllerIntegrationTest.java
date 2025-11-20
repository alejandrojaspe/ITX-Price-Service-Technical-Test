package com.itx.priceservice;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for Price API endpoints
 * Tests validate the 5 required scenarios from the technical test
 */
@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("Price Controller Integration Tests")
class PriceControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    private static final String BASE_URL = "/api/v1/prices";
    private static final Long PRODUCT_ID = 35455L;
    private static final Long BRAND_ID = 1L;

    /**
     * Test 1: Request at 10:00 on day 14 for product 35455 and brand 1 (ZARA)
     * Expected: Price list 1 with price 35.50 EUR
     */
    @Test
    @DisplayName("Test 1: Price query at 2020-06-14 10:00:00")
    void testPriceQuery_Day14At10AM() throws Exception {
        mockMvc.perform(get(BASE_URL)
                        .param("applicationDate", "2020-06-14T10:00:00")
                        .param("productId", PRODUCT_ID.toString())
                        .param("brandId", BRAND_ID.toString()))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(PRODUCT_ID))
                .andExpect(jsonPath("$.brandId").value(BRAND_ID))
                .andExpect(jsonPath("$.priceList").value(1))
                .andExpect(jsonPath("$.startDate").value("2020-06-14T00:00:00"))
                .andExpect(jsonPath("$.endDate").value("2020-12-31T23:59:59"))
                .andExpect(jsonPath("$.price").value(35.50))
                .andExpect(jsonPath("$.currency").value("EUR"));
    }

    /**
     * Test 2: Request at 16:00 on day 14 for product 35455 and brand 1 (ZARA)
     * Expected: Price list 2 with price 25.45 EUR (higher priority)
     */
    @Test
    @DisplayName("Test 2: Price query at 2020-06-14 16:00:00")
    void testPriceQuery_Day14At4PM() throws Exception {
        mockMvc.perform(get(BASE_URL)
                        .param("applicationDate", "2020-06-14T16:00:00")
                        .param("productId", PRODUCT_ID.toString())
                        .param("brandId", BRAND_ID.toString()))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(PRODUCT_ID))
                .andExpect(jsonPath("$.brandId").value(BRAND_ID))
                .andExpect(jsonPath("$.priceList").value(2))
                .andExpect(jsonPath("$.startDate").value("2020-06-14T15:00:00"))
                .andExpect(jsonPath("$.endDate").value("2020-06-14T18:30:00"))
                .andExpect(jsonPath("$.price").value(25.45))
                .andExpect(jsonPath("$.currency").value("EUR"));
    }

    /**
     * Test 3: Request at 21:00 on day 14 for product 35455 and brand 1 (ZARA)
     * Expected: Price list 1 with price 35.50 EUR (promotional period ended)
     */
    @Test
    @DisplayName("Test 3: Price query at 2020-06-14 21:00:00")
    void testPriceQuery_Day14At9PM() throws Exception {
        mockMvc.perform(get(BASE_URL)
                        .param("applicationDate", "2020-06-14T21:00:00")
                        .param("productId", PRODUCT_ID.toString())
                        .param("brandId", BRAND_ID.toString()))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(PRODUCT_ID))
                .andExpect(jsonPath("$.brandId").value(BRAND_ID))
                .andExpect(jsonPath("$.priceList").value(1))
                .andExpect(jsonPath("$.startDate").value("2020-06-14T00:00:00"))
                .andExpect(jsonPath("$.endDate").value("2020-12-31T23:59:59"))
                .andExpect(jsonPath("$.price").value(35.50))
                .andExpect(jsonPath("$.currency").value("EUR"));
    }

    /**
     * Test 4: Request at 10:00 on day 15 for product 35455 and brand 1 (ZARA)
     * Expected: Price list 3 with price 30.50 EUR
     */
    @Test
    @DisplayName("Test 4: Price query at 2020-06-15 10:00:00")
    void testPriceQuery_Day15At10AM() throws Exception {
        mockMvc.perform(get(BASE_URL)
                        .param("applicationDate", "2020-06-15T10:00:00")
                        .param("productId", PRODUCT_ID.toString())
                        .param("brandId", BRAND_ID.toString()))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(PRODUCT_ID))
                .andExpect(jsonPath("$.brandId").value(BRAND_ID))
                .andExpect(jsonPath("$.priceList").value(3))
                .andExpect(jsonPath("$.startDate").value("2020-06-15T00:00:00"))
                .andExpect(jsonPath("$.endDate").value("2020-06-15T11:00:00"))
                .andExpect(jsonPath("$.price").value(30.50))
                .andExpect(jsonPath("$.currency").value("EUR"));
    }

    /**
     * Test 5: Request at 21:00 on day 16 for product 35455 and brand 1 (ZARA)
     * Expected: Price list 4 with price 38.95 EUR
     */
    @Test
    @DisplayName("Test 5: Price query at 2020-06-16 21:00:00")
    void testPriceQuery_Day16At9PM() throws Exception {
        mockMvc.perform(get(BASE_URL)
                        .param("applicationDate", "2020-06-16T21:00:00")
                        .param("productId", PRODUCT_ID.toString())
                        .param("brandId", BRAND_ID.toString()))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(PRODUCT_ID))
                .andExpect(jsonPath("$.brandId").value(BRAND_ID))
                .andExpect(jsonPath("$.priceList").value(4))
                .andExpect(jsonPath("$.startDate").value("2020-06-15T16:00:00"))
                .andExpect(jsonPath("$.endDate").value("2020-12-31T23:59:59"))
                .andExpect(jsonPath("$.price").value(38.95))
                .andExpect(jsonPath("$.currency").value("EUR"));
    }

    /**
     * Additional test: Request with non-existent product should return 404
     */
    @Test
    @DisplayName("Test: Price not found should return 404")
    void testPriceQuery_NotFound() throws Exception {
        mockMvc.perform(get(BASE_URL)
                        .param("applicationDate", "2020-06-14T10:00:00")
                        .param("productId", "99999")
                        .param("brandId", BRAND_ID.toString()))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"));
    }

    /**
     * Additional test: Request with missing parameters should return 400
     */
    @Test
    @DisplayName("Test: Missing parameters should return 400")
    void testPriceQuery_MissingParameters() throws Exception {
        mockMvc.perform(get(BASE_URL)
                        .param("applicationDate", "2020-06-14T10:00:00")
                        .param("productId", PRODUCT_ID.toString()))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    /**
     * Additional test: Request with invalid date format should return 400
     */
    @Test
    @DisplayName("Test: Invalid date format should return 400")
    void testPriceQuery_InvalidDateFormat() throws Exception {
        mockMvc.perform(get(BASE_URL)
                        .param("applicationDate", "invalid-date")
                        .param("productId", PRODUCT_ID.toString())
                        .param("brandId", BRAND_ID.toString()))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}
