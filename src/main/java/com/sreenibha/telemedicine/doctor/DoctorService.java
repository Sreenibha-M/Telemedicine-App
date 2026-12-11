package com.sreenibha.telemedicine.doctor;

import com.sreenibha.telemedicine.audit.AuditService;
import com.sreenibha.telemedicine.doctor.dto.DoctorRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final AuditService auditService;

    public Doctor createDoctor(
            DoctorRequest request) {

        Doctor doctor = Doctor.builder()
                .name(request.getName())
                .specialization(request.getSpecialization())
                .experience(request.getExperience())
                .consultationFee(request.getConsultationFee())
                .available(request.getAvailable())
                .build();
        Doctor savedDoctor =
                doctorRepository.save(doctor);

        auditService.logAction(
                "DOCTOR_CREATED",
                "Doctor",
                savedDoctor.getId(),
                "ADMIN"
        );

        return savedDoctor;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Doctor not found"));
    }
}

