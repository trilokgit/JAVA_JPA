package com.code.youtube.hostalManagement.service;

import com.code.youtube.hostalManagement.entity.Insurance;
import com.code.youtube.hostalManagement.entity.Patient;
import com.code.youtube.hostalManagement.repository.InsuranceRepository;
import com.code.youtube.hostalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsurance(Insurance insurance, Long patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("Patient not found"));
        patient.setInsurance(insurance);
        insurance.setPatient(patient);

        return patient;



    }

}
