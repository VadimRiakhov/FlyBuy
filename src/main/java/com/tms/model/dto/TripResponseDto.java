package com.tms.model.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TripResponseDto {
    private String departureCity;
    private String arrivalCity;
    private LocalDate travelDate;
    private Double maxWeight;
    private Double availableWeight;
}
