package com.sreenibha.telemedicine.consultation.dto;

import lombok.Data;

@Data
public class ConsultationRequest {

    private Long appointmentId;

    private String diagnosis;

    private String doctorNotes;
}