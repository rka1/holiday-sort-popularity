package com.example.sortpopularity.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * JUnit test for HolidayPackageService
 */
@SpringBootTest
public class HolidayPackageServiceTest {

    @Autowired
    private HolidayPackageService service;

    @Test
    void testGetPackagesSortedByPopularity() {
        assertNotNull(service.getPackagesSortedByPopularity());
    }
}