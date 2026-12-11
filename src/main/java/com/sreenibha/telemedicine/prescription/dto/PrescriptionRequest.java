package com.sreenibha.telemedicine.prescription.dto;

import lombok.Data;

@Data
public class PrescriptionRequest {

    private Long consultationId;

    private String medicine;

    private String dosage;

    private String instructions;
}