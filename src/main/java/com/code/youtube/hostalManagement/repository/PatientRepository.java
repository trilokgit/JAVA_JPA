package com.code.youtube.hostalManagement.repository;

import com.code.youtube.hostalManagement.entity.Patient;
import com.code.youtube.hostalManagement.entity.type.BloodGroupType;
import jakarta.websocket.server.PathParam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {


    Patient findByName(String name);

    List<Patient> findByBirthDateOrEmail(LocalDate birthDate,String email);

    @Query("SELECT p FROM Patient p where p.bloodGroup = ?1")
    List<Patient> findByBloodGroup(@PathParam("bloodGroup")BloodGroupType bloodGroup);

}
