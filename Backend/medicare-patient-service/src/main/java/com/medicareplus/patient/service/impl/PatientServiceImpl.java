package com.medicareplus.patient.service.impl;

import com.medicareplus.patient.dto.PatientRequestDto;
import com.medicareplus.patient.dto.PatientResponseDto;
import com.medicareplus.patient.dto.PatientUpdateRequest;
import com.medicareplus.patient.entity.Patient;
import com.medicareplus.patient.enums.PatientStatus;
import com.medicareplus.patient.exception.DuplicatePatientException;
import com.medicareplus.patient.exception.PatientNotFoundException;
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
    @Transactional
    public PatientResponseDto createPatient(
            PatientRequestDto requestDto) {

        if (patientRepository.existsByEmail(requestDto.getEmail())) {
            throw new DuplicatePatientException(
                    "Patient already exists with email: "
                            + requestDto.getEmail()
            );
        }

        Patient patient = patientMapper.toEntity(requestDto);

        Patient savedPatient = patientRepository.save(patient);

        return patientMapper.toResponseDto(savedPatient);
    }

    /**
     * Retrieves a patient using patient ID.
     */
    @Override
    public PatientResponseDto getPatientById(Long patientId) {

        Patient patient = findPatientOrThrow(patientId);

        return patientMapper.toResponseDto(patient);
    }

    /**
     * Retrieves all patients.
     */
    @Override
    public List<PatientResponseDto> getAllPatients() {

        return patientRepository.findAll()
                .stream()
                .map(patientMapper::toResponseDto)
                .toList();
    }


    @Override
    @Transactional
    public PatientResponseDto updatePatient(
            Long patientId,
            PatientUpdateRequest requestDto) {

        Patient patient = findPatientOrThrow(patientId);

        boolean emailChanged =
                !patient.getEmail().equalsIgnoreCase(requestDto.getEmail());

        if (emailChanged
                && patientRepository.existsByEmail(requestDto.getEmail())) {
            throw new DuplicatePatientException(
                    "Another patient already exists with email: "
                            + requestDto.getEmail()
            );
        }

        patientMapper.updateEntity(patient, requestDto);

        Patient updatedPatient = patientRepository.save(patient);

        return patientMapper.toResponseDto(updatedPatient);
    }

    /**
     * Retrieves a patient using email.
     */
    @Override
    public PatientResponseDto getPatientByEmail(String email) {

        Patient patient = patientRepository.findByEmail(email)
                .orElseThrow(() -> new PatientNotFoundException(
                        "Patient not found with email: " + email
                ));

        return patientMapper.toResponseDto(patient);
    }

    /**
     * Searches patients by first name or last name.
     */
    @Override
    public List<PatientResponseDto> searchPatientsByName(String name) {

        String searchTerm = name.trim();

        List<Patient> patients =
                patientRepository.findByFirstNameContainingIgnoreCase(
                        searchTerm
                );

        List<Patient> lastNameMatches =
                patientRepository.findByLastNameContainingIgnoreCase(
                        searchTerm
                );

        return java.util.stream.Stream
                .concat(patients.stream(), lastNameMatches.stream())
                .distinct()
                .map(patientMapper::toResponseDto)
                .toList();
    }


    @Override
    public List<PatientResponseDto> getPatientsByStatus(
            PatientStatus status) {

        return patientRepository.findByStatus(status)
                .stream()
                .map(patientMapper::toResponseDto)
                .toList();
    }


    @Override
    @Transactional
    public void deactivatePatient(Long patientId) {

        Patient patient = findPatientOrThrow(patientId);

        patient.setStatus(PatientStatus.INACTIVE);

        patientRepository.save(patient);
    }


    private Patient findPatientOrThrow(Long patientId) {

        return patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException(
                        "Patient not found with ID: " + patientId
                ));
    }
}
