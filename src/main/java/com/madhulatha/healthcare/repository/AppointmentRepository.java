package com.madhulatha.healthcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.madhulatha.healthcare.Appointment;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Integer> {

    boolean existsByDoctorIdAndDateAndTime(
            int doctorId,
            String date,
            String time
    );
}