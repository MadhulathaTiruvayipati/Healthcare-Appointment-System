package com.madhulatha.healthcare.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.madhulatha.healthcare.Appointment;
import com.madhulatha.healthcare.repository.AppointmentRepository;

@Service
public class AppointmentService {

    private AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public Appointment bookAppointment(Appointment appointment) {

        boolean alreadyBooked =
                appointmentRepository.existsByDoctorIdAndDateAndTime(
                        appointment.getDoctorId(),
                        appointment.getDate(),
                        appointment.getTime()
                );

        if (alreadyBooked) {
            throw new RuntimeException(
                    "Doctor is already booked at this date and time"
            );
        }

        return appointmentRepository.save(appointment);
    }
    
    public Appointment updateAppointment(Appointment appointment) {

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public void cancelAppointment(int id) {
        appointmentRepository.deleteById(id);
    }
}