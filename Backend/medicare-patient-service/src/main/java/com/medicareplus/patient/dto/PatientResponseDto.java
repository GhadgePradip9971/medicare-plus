
package com.medicareplus.patient.dto;

import com.medicareplus.patient.enums.Gender;
import com.medicareplus.patient.enums.PatientStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class PatientResponseDto {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private LocalDate dateOfBirth;

    private Gender gender;

    private String address;

    private PatientStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
