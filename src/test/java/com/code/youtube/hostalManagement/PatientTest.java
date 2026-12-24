package com.code.youtube.hostalManagement;

import com.code.youtube.hostalManagement.entity.Patient;
import com.code.youtube.hostalManagement.entity.type.BloodGroupType;
import com.code.youtube.hostalManagement.repository.PatientRepository;
import com.code.youtube.hostalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatient() {

       Patient patient = new Patient();
       patientRepository.save(patient);
    }

    @Test
    public void testFindById() {
//        Patient p1 = patientRepository.findByName("Trilok");
//        System.out.println(p1);

//        List<Patient> p = patientRepository.findByBirthDateOrEmail(LocalDate.of(2000,05,15),"trdil6osk5s2@gmail.com");
//        for (Patient patient : p) {
//            System.out.println(patient);
//        }

        List<Patient> p = patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);
        for (Patient patient : p) {
            System.out.println(patient);
        }
    }



}
