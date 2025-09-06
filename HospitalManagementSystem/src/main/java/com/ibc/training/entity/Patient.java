package com.ibc.training.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Patient name is mandatory")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Disease is mandatory")
    @Column(nullable = false)
    private String disease;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is mandatory")
    @Column(nullable = false, unique = true)
    private String email;

    @ManyToOne
    @JoinColumn(name = "hospital_id")
    @JsonBackReference   // 👈 Patient is the child, Hospital is parent
    private Hospital hospital;

    @ManyToMany
    @JoinTable(
        name = "doctor_patient",
        joinColumns = @JoinColumn(name = "patient_id"),
        inverseJoinColumns = @JoinColumn(name = "doctor_id")
    )
    @JsonIgnore   // 👈 Prevent recursion with Doctor
    private List<Doctor> doctors = new ArrayList<>();

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDisease() { return disease; }
    public void setDisease(String disease) { this.disease = disease; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Hospital getHospital() { return hospital; }
    public void setHospital(Hospital hospital) { this.hospital = hospital; }

    public List<Doctor> getDoctors() { return doctors; }
    public void setDoctors(List<Doctor> doctors) { this.doctors = doctors; }

    // Constructors
    public Patient(Long id, String name, String disease, String email, Hospital hospital, List<Doctor> doctors) {
        this.id = id;
        this.name = name;
        this.disease = disease;
        this.email = email;
        this.hospital = hospital;
        this.doctors = doctors;
    }

    public Patient() {}

    @Override
    public String toString() {
        return "Patient [id=" + id + ", name=" + name + ", disease=" + disease + 
               ", email=" + email + "]";
        // ⚠️ Removed hospital & doctors from toString() to avoid recursion in logs
    }
}
