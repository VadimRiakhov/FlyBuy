package com.tms.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "DTO для создания поездки")
@Data
public class TripCreateRequestDto {
    private Long userId;
    private String departureCity;
    private String arrivalCity;
    private LocalDate travelDate;
    private Double maxWeight;
}
