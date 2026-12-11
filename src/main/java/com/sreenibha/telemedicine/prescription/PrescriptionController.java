package com.sreenibha.telemedicine.prescription;

import com.sreenibha.telemedicine.prescription.dto.PrescriptionRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @PostMapping
    public Prescription createPrescription(
            @RequestBody PrescriptionRequest request) {

        return prescriptionService
                .createPrescription(request);
    }
}