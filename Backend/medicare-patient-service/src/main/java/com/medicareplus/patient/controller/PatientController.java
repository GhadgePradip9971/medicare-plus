package com.medicareplus.patient.controller;

import com.medicareplus.patient.dto.PatientPageResponse;
import com.medicareplus.patient.dto.PatientRequestDto;
import com.medicareplus.patient.dto.PatientResponseDto;
import com.medicareplus.patient.dto.PatientUpdateRequest;
import com.medicareplus.patient.enums.PatientStatus;
import com.medicareplus.patient.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
@Tag(name = "Patient Management", description = "APIs for managing patient profiles")
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    @Operation(summary = "Register a new patient")
    public ResponseEntity<PatientResponseDto> createPatient( @Valid @RequestBody PatientRequestDto requestDto){
        PatientResponseDto response = patientService.createPatient(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

   @GetMapping("/{id}")
    @Operation(summary = "Get patient by ID")
    public ResponseEntity<PatientResponseDto> getPatientById(
            @PathVariable Long id) {

        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @GetMapping
    @Operation(summary = "Get all patients")
    public ResponseEntity<List<PatientResponseDto>> getAllPatients() {

        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update patient details")
    public ResponseEntity<PatientResponseDto> updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody PatientUpdateRequest requestDto) {

        return ResponseEntity.ok(patientService.updatePatient(id, requestDto));
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get patient by email")
    public ResponseEntity<PatientResponseDto> getPatientByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(patientService.getPatientByEmail(email));
    }

    @GetMapping("/search")
    @Operation(summary = "Search patients by first or last name")
    public ResponseEntity<List<PatientResponseDto>> searchPatients(
            @RequestParam String name) {

        return ResponseEntity.ok(patientService.searchPatientsByName(name));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get patients by status")
    public ResponseEntity<List<PatientResponseDto>> getPatientsByStatus(
            @PathVariable PatientStatus status) {

        return ResponseEntity.ok(patientService.getPatientsByStatus(status));
    }

    @PatchMapping("/{id}/deactivate")
    @Operation(summary = "Deactivate a patient")
    public ResponseEntity<Void> deactivatePatient(
            @PathVariable Long id) {

        patientService.deactivatePatient(id);
        return ResponseEntity.noContent().build();
    }



    @GetMapping("/paginated")
    @Operation(summary = "Get patients with pagination and sorting")
    public ResponseEntity<PatientPageResponse> getAllPatientsPaginated(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(defaultValue = "id") String sortBy,

            @RequestParam(defaultValue = "ASC") String sortDirection) {

        return ResponseEntity.ok(
                patientService.getAllPatientsPaginated(
                        page, size, sortBy, sortDirection
                )
        );
    }




}
