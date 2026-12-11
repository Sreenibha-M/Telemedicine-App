package com.sreenibha.telemedicine.doctor;

import com.sreenibha.telemedicine.doctor.dto.DoctorRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Doctor API",
        description = "Doctor management endpoints")
@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;
    @Operation(
            summary = "Create Doctor",
            description = "Adds a new doctor")
    @PostMapping
    public Doctor createDoctor(
            @RequestBody DoctorRequest request) {

        return doctorService.createDoctor(request);
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {

        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(
            @PathVariable Long id) {

        return doctorService.getDoctorById(id);
    }

}