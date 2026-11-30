
package com.madhulatha.healthcare.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.madhulatha.healthcare.Patient;
import com.madhulatha.healthcare.repository.PatientRepository;

@RestController
public class PatientController {

    private PatientRepository patientRepository;

    public PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @PostMapping("/patients")
    public ResponseEntity<?> addPatient(@RequestBody Patient patient) {

        if (patientRepository.existsByName(patient.getName())) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Patient already exists!");

        }

        Patient savedPatient =
                patientRepository.save(patient);

        return ResponseEntity.ok(savedPatient);
    }

    @GetMapping("/patients")
    public List<Patient> getPatients() {

        return patientRepository.findAll();

    }
}

