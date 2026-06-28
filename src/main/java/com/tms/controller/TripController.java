package com.tms.controller;

import com.tms.model.Trip;
import com.tms.model.dto.TripCreateRequestDto;
import com.tms.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/trips")
public class TripController {
    private final TripService tripService;

    @GetMapping
    public ResponseEntity<List<Trip>> findAll() {
        return new ResponseEntity<>(tripService.getAllTrips(),  HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Trip> createTrip(@RequestBody TripCreateRequestDto tripRequest) {
        Trip createdTrip = tripService.createTrip(tripRequest);
        return new ResponseEntity<>(createdTrip,  HttpStatus.CREATED);
    }
}
