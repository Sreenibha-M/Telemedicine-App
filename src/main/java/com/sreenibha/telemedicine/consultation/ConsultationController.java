package com.sreenibha.telemedicine.consultation;

import com.sreenibha.telemedicine.consultation.dto.ConsultationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/consultations")
@RequiredArgsConstructor
public class ConsultationController {

    private final ConsultationService consultationService;

    @PostMapping
    public Consultation createConsultation(
            @RequestBody ConsultationRequest request) {

        return consultationService
                .createConsultation(request);
    }
}