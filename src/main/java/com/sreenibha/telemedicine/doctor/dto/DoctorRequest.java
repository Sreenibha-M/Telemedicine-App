package com.sreenibha.telemedicine.doctor.dto;

import lombok.Data;

@Data
public class DoctorRequest {

    private String name;

    private String specialization;

    private Integer experience;

    private Double consultationFee;

    private Boolean available;
}