package com.sreenibha.telemedicine.availability;

import com.sreenibha.telemedicine.availability.dto.AvailabilityRequest;
import com.sreenibha.telemedicine.doctor.Doctor;
import com.sreenibha.telemedicine.doctor.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvailabilityService {

    private final AvailabilityRepository availabilityRepository;
    private final DoctorRepository doctorRepository;

    public AvailabilitySlot createSlot(
            AvailabilityRequest request) {

        if (request.getDoctorId() == null) {

            throw new RuntimeException(
                    "Doctor ID cannot be null");
        }

        if (request.getStartTime() == null ||
                request.getEndTime() == null) {

            throw new RuntimeException(
                    "Start Time and End Time are required");
        }

        Doctor doctor =
                doctorRepository.findById(
                                request.getDoctorId())
                        .orElseThrow(() ->
                                new RuntimeException("Doctor not found"));
        LocalDateTime startTime =
                LocalDateTime.parse(request.getStartTime());

        LocalDateTime endTime =
                LocalDateTime.parse(request.getEndTime());

        boolean exists =
                availabilityRepository
                        .existsByDoctor_IdAndStartTimeAndEndTime(
                                doctor.getId(),
                                startTime,
                                endTime
                        );
        System.out.println("Exists = " + exists);
        if (exists) {
            throw new RuntimeException(
                    "Slot already exists for this doctor");
        }
        if (request.getDoctorId() == null) {

            throw new RuntimeException(
                    "Doctor ID cannot be null");
        }

        AvailabilitySlot slot =
                AvailabilitySlot.builder()
                        .doctor(doctor)
                        .startTime(startTime)
                        .endTime(endTime)
                        .booked(false)
                        .build();

        return availabilityRepository.save(slot);
    }

    public List<AvailabilitySlot> getSlots(
            Long doctorId) {

        return availabilityRepository
                .findByDoctorId(doctorId);
    }
}