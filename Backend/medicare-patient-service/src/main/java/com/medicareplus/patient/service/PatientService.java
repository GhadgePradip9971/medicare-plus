
package com.medicareplus.patient.service;

import com.medicareplus.patient.dto.PatientRequestDto;
import com.medicareplus.patient.dto.PatientResponseDto;
import com.medicareplus.patient.dto.PatientUpdateRequest;
import com.medicareplus.patient.enums.PatientStatus;

import java.util.List;

public interface PatientService {

    PatientResponseDto createPatient(PatientRequestDto requestDto);

    PatientResponseDto getPatientById(Long patientId);

    List<PatientResponseDto> getAllPatients();

    PatientResponseDto updatePatient(
            Long patientId,
            PatientUpdateRequest requestDto
    );

    PatientResponseDto getPatientByEmail(String email);

    List<PatientResponseDto> searchPatientsByName(String name);

    List<PatientResponseDto> getPatientsByStatus(
            PatientStatus status
    );

    void deactivatePatient(Long patientId);
}
