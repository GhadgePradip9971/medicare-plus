package com.medicareplus.patient.repository;

import com.medicareplus.patient.entity.Patient;
import com.medicareplus.patient.enums.PatientStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {


    // Find patient using email
    Optional<Patient> findByEmail(String email);
    // Check whether email already exists
    boolean existsByEmail(String email);

    // Find patients by first name
    List<Patient> findByFirstNameContainingIgnoreCase(String firstName);

    // Find patients by last name
    List<Patient> findByLastNameContainingIgnoreCase(String lastName);

    // Find patients by status
    List<Patient> findByStatus(PatientStatus status);

}
