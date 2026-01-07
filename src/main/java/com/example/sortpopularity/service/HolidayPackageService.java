package com.example.sortpopularity.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sortpopularity.entity.HolidayPackage;
import com.example.sortpopularity.repository.HolidayPackageRepository;
import com.example.sortpopularity.exception.ResourceNotFoundException;
@Service
public class HolidayPackageService {

    private static final Logger logger =
            LogManager.getLogger(HolidayPackageService.class);

    @Autowired
    private HolidayPackageRepository repository;

    // SAVE PACKAGE (JSON → DB)
    public HolidayPackage addPackage(HolidayPackage holidayPackage) {
        logger.info("Adding holiday package: {}", holidayPackage.getPackageName());
        return repository.save(holidayPackage);
    }

    // SORT BY POPULARITY
    

    public List<HolidayPackage> getPackagesSortedByPopularity() {

        List<HolidayPackage> packages =
                repository.findAllByOrderByPopularityDesc();

        if (packages.isEmpty()) {
            throw new ResourceNotFoundException("No holiday packages found");
        }

        return packages;
    }
}