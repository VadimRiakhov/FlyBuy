package com.tms.util;

import com.tms.model.Trip;
import com.tms.model.User;
import com.tms.model.dto.TripCreateRequestDto;
import com.tms.model.dto.TripResponseDto;
import com.tms.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class TripMapper {
    public Trip mapFromTripCreateRequestDtotoTrip(TripCreateRequestDto tripRequest, User user) {
        if(tripRequest == null){
            throw new NullPointerException();
        }
        Trip trip = new Trip();
        trip.setDepartureCity(tripRequest.getDepartureCity());
        trip.setArrivalCity(tripRequest.getArrivalCity());
        trip.setTravelDate(tripRequest.getTravelDate());
        trip.setMaxWeight(tripRequest.getMaxWeight());
        trip.setAvailableWeight(tripRequest.getMaxWeight());
        trip.setUser(user);
        return trip;
    }

    public TripResponseDto mapFromTripToResponseDto(Trip trip) {
        if(trip == null){
            throw new NullPointerException();
        }
        TripResponseDto tripResponseDto = new TripResponseDto();
        tripResponseDto.setDepartureCity(trip.getDepartureCity());
        tripResponseDto.setArrivalCity(trip.getArrivalCity());
        tripResponseDto.setTravelDate(trip.getTravelDate());
        tripResponseDto.setMaxWeight(trip.getMaxWeight());
        tripResponseDto.setAvailableWeight(trip.getMaxWeight());
        return tripResponseDto;
    }
}
