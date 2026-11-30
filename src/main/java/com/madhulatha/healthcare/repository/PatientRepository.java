package com.madhulatha.healthcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.madhulatha.healthcare.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

    boolean existsByName(String name);

}