package com.ibc.training.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Hospital name is mandatory")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Hospital address is mandatory")
    @Column(nullable = false)
    private String address;

    // Hospital -> Doctor (OneToMany)
    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
    @JsonManagedReference   // 👈 pairs with Doctor.hospital
    private List<Doctor> doctors = new ArrayList<>();

    // Hospital -> Patient (OneToMany)
    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
    @JsonManagedReference   // 👈 pairs with Patient.hospital
    private List<Patient> patients = new ArrayList<>();

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public List<Doctor> getDoctors() { return doctors; }
    public void setDoctors(List<Doctor> doctors) { this.doctors = doctors; }

    public List<Patient> getPatients() { return patients; }
    public void setPatients(List<Patient> patients) { this.patients = patients; }

    // Constructors
    public Hospital(Long id, String name, String address, List<Doctor> doctors, List<Patient> patients) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.doctors = doctors;
        this.patients = patients;
    }

    public Hospital() {}
}
