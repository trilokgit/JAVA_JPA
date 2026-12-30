package com.code.youtube.hostalManagement.entity;

import com.code.youtube.hostalManagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@ToString
@Getter
@Setter
//@Table(
//        name="patient",
//        uniqueConstraints = {
//                @UniqueConstraint(
//                        name = "unique_patient_email", columnNames = {"email"}
//                ),
//                @UniqueConstraint(name = "unique_patient_name_birthdate", columnNames = {"name","birthdate"})
//
//        },
//        indexes = {
//                @Index(name="idx_patient_birth_date",columnList = "birthDate")
//        }
//)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false,length = 15)
    private String name;

    @ToString.Exclude
    private LocalDate birthDate;

    private String gender;

    @Column(unique = true)
    private String email;

    private int age;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createDate;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;

    @OneToOne(cascade = {CascadeType.ALL},optional = true)
    @JoinColumn(name = "insurance_id")
    private Insurance insurance;

   @OneToMany(mappedBy = "patient",cascade = {CascadeType.REMOVE},orphanRemoval = true)
   @ToString.Exclude
   private List<Appointment> appointments = new ArrayList<>();


}
