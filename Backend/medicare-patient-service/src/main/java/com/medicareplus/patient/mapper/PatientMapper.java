
package com.medicareplus.patient.mapper;

import com.medicareplus.patient.dto.PatientRequestDto;
import com.medicareplus.patient.dto.PatientResponseDto;
import com.medicareplus.patient.dto.PatientUpdateRequest;
import com.medicareplus.patient.entity.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {

    /**
     * Converts patient creation request DTO into Patient entity.
     */
    public Patient toEntity(PatientRequestDto requestDto) {

        Patient patient = new Patient();

        patient.setFirstName(requestDto.getFirstName());
        patient.setLastName(requestDto.getLastName());
        patient.setEmail(requestDto.getEmail());
        patient.setPhone(requestDto.getPhone());
        patient.setDateOfBirth(requestDto.getDateOfBirth());
        patient.setGender(requestDto.getGender());
        patient.setAddress(requestDto.getAddress());

        return patient;
    }

    /**
     * Updates an existing Patient entity using update request DTO.
     */
    public void updateEntity(
            Patient patient,
            PatientUpdateRequest requestDto) {

        patient.setFirstName(requestDto.getFirstName());
        patient.setLastName(requestDto.getLastName());
        patient.setEmail(requestDto.getEmail());
        patient.setPhone(requestDto.getPhone());
        patient.setDateOfBirth(requestDto.getDateOfBirth());
        patient.setGender(requestDto.getGender());
        patient.setAddress(requestDto.getAddress());
    }

    /**
     * Converts Patient entity into response DTO.
     */
    public PatientResponseDto toResponseDto(Patient patient) {

        return PatientResponseDto.builder()
                .id(patient.getId())
                .firstName(patient.getFirstName())
                .lastName(patient.getLastName())
                .email(patient.getEmail())
                .phone(patient.getPhone())
                .dateOfBirth(patient.getDateOfBirth())
                .gender(patient.getGender())
                .address(patient.getAddress())
                .status(patient.getStatus())
                .createdAt(patient.getCreatedAt())
                .updatedAt(patient.getUpdatedAt())
                .build();
    }
}
