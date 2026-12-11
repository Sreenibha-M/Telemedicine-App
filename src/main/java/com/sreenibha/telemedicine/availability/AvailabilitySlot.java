package com.sreenibha.telemedicine.availability;

import com.sreenibha.telemedicine.doctor.Doctor;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "availability_slots",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {
                        "doctor_id",
                        "start_time",
                        "end_time"
                }))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvailabilitySlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Boolean booked;

}

