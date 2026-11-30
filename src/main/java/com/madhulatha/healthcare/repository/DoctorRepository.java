package com.madhulatha.healthcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.madhulatha.healthcare.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

    boolean existsByName(String name);

}