package com.code.youtube.hostalManagement.repository;

import com.code.youtube.hostalManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}