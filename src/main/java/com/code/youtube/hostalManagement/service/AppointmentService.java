package com.code.youtube.hostalManagement.service;

import com.code.youtube.hostalManagement.entity.Appointment;
import com.code.youtube.hostalManagement.entity.Doctor;
import com.code.youtube.hostalManagement.entity.Patient;
import com.code.youtube.hostalManagement.repository.AppointmentRepository;
import com.code.youtube.hostalManagement.repository.DoctorRepository;
import com.code.youtube.hostalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId){

        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId() != null){
            throw new IllegalArgumentException("Appointment already exists");
        }

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        appointmentRepository.save(appointment);

        appointmentRepository.save(appointment);

        patient.getAppointments().add(appointment);

        return appointment;
    }

    @Transactional
    public Appointment assignNewDoctorToAppointment(Long appointmentId, Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        appointment.setDoctor(doctor);
        return appointment;
    }

}
