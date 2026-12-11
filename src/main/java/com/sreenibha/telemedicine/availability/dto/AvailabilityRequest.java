package com.sreenibha.telemedicine.availability.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AvailabilityRequest {

    private Long doctorId;

    private String startTime;

    private String endTime;
}