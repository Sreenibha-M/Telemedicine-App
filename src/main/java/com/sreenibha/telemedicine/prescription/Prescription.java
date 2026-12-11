package com.sreenibha.telemedicine.prescription;

import com.sreenibha.telemedicine.consultation.Consultation;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "prescriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "consultation_id")
    private Consultation consultation;

    private String medicine;

    private String dosage;

    private String instructions;
}