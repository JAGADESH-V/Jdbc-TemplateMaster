package com.hibernate.entity;


import com.hibernate.enums.Gender;
import com.hibernate.enums.PetType;
import jakarta.persistence.*;

import java.time.LocalDate;


@Entity
@Table(name="owner_table")
public class Owner {
    @Id
    private int id;
    @Column(name="first_name",nullable = false)
    private String firstName;
    @Column(name="last_name",nullable = false)
    private String lastName;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;
    @Column(name="city",nullable = false)
    private String city;
    @Column(name="state",nullable = false)
    private String state;
    @Column(name="mobile_no",nullable = false)
    private String mobileNumber;
    @Column(name = "email_id",nullable = false)
    private String emailId;
    @Column(name = "pet_id",nullable = false)
    private int petId;
    @Column(name="pet_name",nullable = false)
    private String petName;
    @Column(name = "pet_dob",nullable = false)
    private LocalDate petBirthDate;
    @Enumerated(value=EnumType.STRING)
    @Column(nullable = false)
    private Gender petGender;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private PetType petType;
}