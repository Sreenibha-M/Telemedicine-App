package com.sreenibha.telemedicine.availability;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AvailabilityRepository
        extends JpaRepository<AvailabilitySlot, Long> {

    List<AvailabilitySlot> findByDoctorId(Long doctorId);
    boolean existsByDoctor_IdAndStartTimeAndEndTime(
            Long doctorId,
            LocalDateTime startTime,
            LocalDateTime endTime);
}