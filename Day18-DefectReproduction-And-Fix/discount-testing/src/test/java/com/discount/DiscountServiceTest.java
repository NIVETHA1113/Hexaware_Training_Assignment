package com.discount;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import java.io.IOException;

public class DiscountServiceTest {

    static Path resource;
    DiscountService service;

    @BeforeAll
    static void setupResource() throws IOException {
        resource = Files.createTempFile("discount-rules", ".txt");
        Files.writeString(resource, "Maximum discount: 20%");
        System.out.println("Shared resource initialized");
    }

    @BeforeEach
    void setup() {
        service = new DiscountService();
        System.out.println("Discount service initialized");
    }

    @Test
    void testCouponAndLoyalty() {
        assertEquals(850.0,
            service.calculatePrice(1000, true, true), 0.001);
    }

    @Test
    void testBelowDiscountCap() {
        assertEquals(810.0,
            service.applyDiscount(1000, 19), 0.001);
    }

    @Test
    void testAtDiscountCap() {
        assertEquals(800.0,
            service.applyDiscount(1000, 20), 0.001);
    }

    @Test
    void testAboveDiscountCap() {
        assertEquals(800.0,
            service.applyDiscount(1000, 21), 0.001);
    }

    @Test
    void testInvalidAmount() {
        assertThrows(IllegalArgumentException.class,
            () -> service.applyDiscount(-1000, 10));
    }

    @Test
    void testZeroAmount() {
        assertThrows(IllegalArgumentException.class,
            () -> service.applyDiscount(0, 10));
    }

    @Test
    void testInvalidDiscount() {
        assertThrows(IllegalArgumentException.class,
            () -> service.applyDiscount(1000, -5));
    }

    @Test
    void testSharedResource() throws IOException {
        assertEquals("Maximum discount: 20%",
            Files.readString(resource));
    }

    @AfterAll
    static void cleanupResource() throws IOException {
        Files.deleteIfExists(resource);
        System.out.println("Shared resource released");
    }
}