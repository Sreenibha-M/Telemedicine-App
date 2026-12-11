package com.sreenibha.telemedicine.appointment;

import com.sreenibha.telemedicine.appointment.dto.AppointmentRequest;
import com.sreenibha.telemedicine.availability.AvailabilityRepository;
import com.sreenibha.telemedicine.availability.AvailabilitySlot;
import com.sreenibha.telemedicine.user.User;
import com.sreenibha.telemedicine.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final AvailabilityRepository availabilityRepository;

    public Appointment bookAppointment(
            AppointmentRequest request) {

        User patient =
                userRepository.findById(
                                request.getPatientId())
                        .orElseThrow();

        AvailabilitySlot slot =
                availabilityRepository.findById(
                                request.getSlotId())
                        .orElseThrow();

        if (slot.getBooked()) {
            throw new RuntimeException(
                    "Slot already booked");
        }

        slot.setBooked(true);

        availabilityRepository.save(slot);

        Appointment appointment =
                Appointment.builder()
                        .patient(patient)
                        .slot(slot)
                        .status("BOOKED")
                        .build();
        Appointment savedAppointment =
                appointmentRepository
                        .save(appointment);


        return appointmentRepository
                .save(appointment);
    }
    public List<Appointment> getAppointmentsByPatient(
            Long patientId) {

        return appointmentRepository
                .findByPatient_Id(patientId);
    }
}
