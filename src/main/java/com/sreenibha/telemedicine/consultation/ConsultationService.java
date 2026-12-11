package com.sreenibha.telemedicine.consultation;

import com.sreenibha.telemedicine.appointment.Appointment;
import com.sreenibha.telemedicine.appointment.AppointmentRepository;
import com.sreenibha.telemedicine.consultation.dto.ConsultationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final AppointmentRepository appointmentRepository;

    public Consultation createConsultation(
            ConsultationRequest request) {

        Appointment appointment =
                appointmentRepository.findById(
                                request.getAppointmentId())
                        .orElseThrow();

        Consultation consultation =
                Consultation.builder()
                        .appointment(appointment)
                        .diagnosis(request.getDiagnosis())
                        .doctorNotes(request.getDoctorNotes())
                        .status("COMPLETED")
                        .build();

        return consultationRepository.save(
                consultation);
    }
}