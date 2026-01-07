package com.example.sortpopularity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.sortpopularity.entity.HolidayPackage;
import com.example.sortpopularity.service.HolidayPackageService;

@RestController
@RequestMapping("/api/packages")
public class HolidayPackageController {

    @Autowired
    private HolidayPackageService service;

    // POST API → INSERT DATA USING JSON
    @PostMapping("/add")
    public HolidayPackage addPackage(@RequestBody HolidayPackage holidayPackage) {
        return service.addPackage(holidayPackage);
    }

    // GET API → SORT BY POPULARITY
    @GetMapping("/sort/popularity")
    public List<HolidayPackage> sortByPopularity() {
        return service.getPackagesSortedByPopularity();
    }
}