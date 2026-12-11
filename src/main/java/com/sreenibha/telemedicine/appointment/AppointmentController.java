package com.sreenibha.telemedicine.appointment;

import com.sreenibha.telemedicine.appointment.dto.AppointmentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public Appointment bookAppointment(
            @RequestBody AppointmentRequest request) {

        return appointmentService
                .bookAppointment(request);
    }
    @GetMapping("/test")
    public String test() {
        return "Appointment Controller Working";
    }
    @GetMapping("/patient/{patientId}")
    public List<Appointment> getAppointments(
            @PathVariable Long patientId) {

        return appointmentService
                .getAppointmentsByPatient(patientId);
    }
}