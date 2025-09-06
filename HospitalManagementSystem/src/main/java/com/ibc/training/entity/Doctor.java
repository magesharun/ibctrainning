package com.ibc.training.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Doctor name is mandatory")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Specialization is mandatory")
    @Column(nullable = false)
    private String specialization;

    @ManyToOne
    @JoinColumn(name = "hospital_id")
    @JsonBackReference   // 👈 prevents recursion with Hospital
    private Hospital hospital;

    @ManyToMany(mappedBy = "doctors")
    @JsonIgnore   // 👈 prevents recursion with Patient
    private List<Patient> patients = new ArrayList<>();

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public Hospital getHospital() { return hospital; }
    public void setHospital(Hospital hospital) { this.hospital = hospital; }

    public List<Patient> getPatients() { return patients; }
    public void setPatients(List<Patient> patients) { this.patients = patients; }

    // Constructors
    public Doctor(Long id, String name, String specialization, Hospital hospital, List<Patient> patients) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.hospital = hospital;
        this.patients = patients;
    }

    public Doctor() {}
}
