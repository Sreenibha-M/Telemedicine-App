package com.sreenibha.telemedicine.appointment;

import com.sreenibha.telemedicine.availability.AvailabilitySlot;
import com.sreenibha.telemedicine.user.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private User patient;

    @OneToOne
    @JoinColumn(name = "slot_id")
    private AvailabilitySlot slot;

    private String status;
}