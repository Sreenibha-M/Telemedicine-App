package com.sreenibha.telemedicine.appointment.dto;

import lombok.Data;

@Data
public class AppointmentRequest {

    private Long patientId;

    private Long slotId;
}
