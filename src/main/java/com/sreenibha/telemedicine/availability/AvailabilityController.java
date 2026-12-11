package com.sreenibha.telemedicine.availability;

import com.sreenibha.telemedicine.availability.dto.AvailabilityRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/availability")
@RequiredArgsConstructor
public class AvailabilityController {

    private final AvailabilityService availabilityService;
    @PostMapping
    public AvailabilitySlot createSlot(
            @Valid @RequestBody AvailabilityRequest request) {

        return availabilityService.createSlot(request);
    }


    @GetMapping("/{doctorId}")
    public List<AvailabilitySlot> getSlots(
            @PathVariable Long doctorId) {

        return availabilityService.getSlots(doctorId);
    }
}