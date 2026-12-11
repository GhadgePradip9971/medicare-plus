package com.medicareplus.patient.service.impl;

import com.medicareplus.patient.dto.PatientRequestDto;
import com.medicareplus.patient.dto.PatientResponseDto;
import com.medicareplus.patient.dto.PatientUpdateRequest;
import com.medicareplus.patient.entity.Patient;
import com.medicareplus.patient.enums.PatientStatus;
import com.medicareplus.patient.mapper.PatientMapper;
import com.medicareplus.patient.repository.PatientRepository;
import com.medicareplus.patient.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PatientServiceImpl implements PatientService {


    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;
    @Override
    @Transactional(readOnly = true)
    public PatientResponseDto createPatient(
            PatientRequestDto requestDto) {

        if (patientRepository.existsByEmail(requestDto.getEmail())) {
            throw new IllegalArgumentException(
                    "Patient already exists with email: "
                            + requestDto.getEmail()
            );
        }

        Patient patient = patientMapper.toEntity(requestDto);

        Patient savedPatient = patientRepository.save(patient);

        return patientMapper.toResponseDto(savedPatient);
    }


    @Override
    public PatientResponseDto getPatientById(Long patientId) {
        return null;
    }

    @Override
    public List<PatientResponseDto> getAllPatients() {
        return List.of();
    }

    @Override
    public PatientResponseDto updatePatient(Long patientId, PatientUpdateRequest requestDto) {
        return null;
    }

    @Override
    public PatientResponseDto getPatientByEmail(String email) {
        return null;
    }

    @Override
    public List<PatientResponseDto> searchPatientsByName(String name) {
        return List.of();
    }

    @Override
    public List<PatientResponseDto> getPatientsByStatus(PatientStatus status) {
        return List.of();
    }

    @Override
    public void deactivatePatient(Long patientId) {

    }
}
