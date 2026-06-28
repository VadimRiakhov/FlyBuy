package com.tms.service;

import com.tms.model.Trip;
import com.tms.model.User;
import com.tms.model.dto.TripCreateRequestDto;
import com.tms.repository.TripRepository;
import com.tms.repository.UserRepository;
import com.tms.util.TripMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j

@RequiredArgsConstructor
@Service
public class TripService {
    private final TripRepository tripRepository;
    private final UserRepository userRepository;
    private final TripMapper tripMapper;

    public List<Trip> getAllTrips(){
        return tripRepository.findAll();
    }

    public Trip createTrip(TripCreateRequestDto tripRequest) {
        log.debug("IN TripService: createTrip");
        User user = userRepository.findById(tripRequest.getUserId()).orElseThrow(()->new EntityNotFoundException("User not found"));
        Trip savedTrip = tripRepository.save(tripMapper.mapFromTripCreateRequestDtotoTrip(tripRequest, user));
        log.debug("OUT TripService: createTrip");
        return savedTrip;
    }
}
