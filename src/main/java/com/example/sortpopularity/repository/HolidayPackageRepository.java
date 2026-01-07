package com.example.sortpopularity.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sortpopularity.entity.HolidayPackage;

/**
 * Repository for HolidayPackage
 */
@Repository
public interface HolidayPackageRepository
        extends JpaRepository<HolidayPackage, Long> {

    List<HolidayPackage> findAllByOrderByPopularityDesc();
}