package com.sreenibha.telemedicine.analytics;

import com.sreenibha.telemedicine.analytics.dto.AnalyticsResponse;
import com.sreenibha.telemedicine.appointment.AppointmentRepository;
import com.sreenibha.telemedicine.consultation.ConsultationRepository;
import com.sreenibha.telemedicine.doctor.DoctorRepository;
import com.sreenibha.telemedicine.prescription.PrescriptionRepository;
import com.sreenibha.telemedicine.user.Role;
import com.sreenibha.telemedicine.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AnalyticsController {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;
    private final ConsultationRepository consultationRepository;
    private final PrescriptionRepository prescriptionRepository;

    @GetMapping("/analytics")
    public AnalyticsResponse getAnalytics() {

        long doctors = doctorRepository.count();

        long patients = userRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == Role.PATIENT)
                .count();

        long appointments = appointmentRepository.count();

        long consultations = consultationRepository.count();

        long prescriptions = prescriptionRepository.count();

        return new AnalyticsResponse(
                doctors,
                patients,
                appointments,
                consultations,
                prescriptions
        );
    }
}