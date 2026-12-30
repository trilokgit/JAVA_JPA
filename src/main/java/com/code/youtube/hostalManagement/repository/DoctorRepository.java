package com.code.youtube.hostalManagement.repository;

import com.code.youtube.hostalManagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}