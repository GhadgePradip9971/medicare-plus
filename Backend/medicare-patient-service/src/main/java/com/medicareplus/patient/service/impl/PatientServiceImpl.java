package com.medicareplus.patient.service.impl;

import com.medicareplus.patient.dto.PatientPageResponse;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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


    @Override
    public PatientPageResponse getAllPatientsPaginated(
            int page,
            int size,
            String sortBy,
            String sortDirection) {

        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page size must be between 1 and 100"
            );
        }

        List<String> allowedSortFields = List.of(
                "id", "firstName", "lastName",
                "email", "createdAt"
        );

        if (!allowedSortFields.contains(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid sort field: " + sortBy
            );
        }

        Sort.Direction direction;

        try {
            direction = Sort.Direction.fromString(sortDirection);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException(
                    "Sort direction must be ASC or DESC"
            );
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direction, sortBy)
        );

        Page<Patient> patientPage = patientRepository.findAll(pageable);

        List<PatientResponseDto> patients = patientPage
                .getContent()
                .stream()
                .map(patientMapper::toResponseDto)
                .toList();

        return PatientPageResponse.builder()
                .patients(patients)
                .pageNumber(patientPage.getNumber())
                .pageSize(patientPage.getSize())
                .totalElements(patientPage.getTotalElements())
                .totalPages(patientPage.getTotalPages())
                .first(patientPage.isFirst())
                .last(patientPage.isLast())
                .empty(patientPage.isEmpty())
                .build();
    }











    private Patient findPatientOrThrow(Long patientId) {

        return patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException(
                        "Patient not found with ID: " + patientId
                ));
    }
}
