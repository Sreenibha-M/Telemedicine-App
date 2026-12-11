package com.sreenibha.telemedicine.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AnalyticsResponse {

    private long totalDoctors;
    private long totalPatients;
    private long totalAppointments;
    private long totalConsultations;
    private long totalPrescriptions;
}