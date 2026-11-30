package com.madhulatha.healthcare.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.madhulatha.healthcare.Doctor;
import com.madhulatha.healthcare.repository.DoctorRepository;

@RestController
public class DoctorController {

    private DoctorRepository doctorRepository;

    public DoctorController(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @PostMapping("/doctors")
    public ResponseEntity<?> addDoctor(@RequestBody Doctor doctor) {

        if (doctorRepository.existsByName(doctor.getName())) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Doctor already exists!");

        }

        Doctor savedDoctor =
                doctorRepository.save(doctor);

        return ResponseEntity.ok(savedDoctor);
    }

    @GetMapping("/doctors")
    public List<Doctor> getDoctors() {

        return doctorRepository.findAll();

    }
}