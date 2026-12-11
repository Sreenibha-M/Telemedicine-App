package com.sreenibha.telemedicine.prescription;

import com.sreenibha.telemedicine.consultation.Consultation;
import com.sreenibha.telemedicine.consultation.ConsultationRepository;
import com.sreenibha.telemedicine.prescription.dto.PrescriptionRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final ConsultationRepository consultationRepository;

    public Prescription createPrescription(
            PrescriptionRequest request) {

        Consultation consultation =
                consultationRepository
                        .findById(
                                request.getConsultationId())
                        .orElseThrow();

        Prescription prescription =
                Prescription.builder()
                        .consultation(consultation)
                        .medicine(request.getMedicine())
                        .dosage(request.getDosage())
                        .instructions(request.getInstructions())
                        .build();

        return prescriptionRepository.save(
                prescription);
    }
}