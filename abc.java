package com.ibc.training.controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.validation.annotation.Validated;

import org.springframework.web.bind.annotation.DeleteMapping;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
 
import com.ibc.training.entity.Patient;

import com.ibc.training.exception.ResourceNotFoundException;

import com.ibc.training.service.PatientService;
 
import jakarta.validation.Valid;
 
@RestController

@RequestMapping("/api/patients")

@Validated

public class PatientController {

    @Autowired

    private PatientService patientService;

    @PostMapping

    public ResponseEntity<Patient> createPatient(@Valid @RequestBody Patient patient) {

        Patient created = patientService.createPatient(patient);

        return ResponseEntity.ok(created);

    }

    @GetMapping("/{id}")

    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) throws ResourceNotFoundException {

        Patient patient = patientService.getPatientById(id);

        System.out.println("patient"+patient);

        return ResponseEntity.ok(patient);

    }

    @GetMapping

    public ResponseEntity<List<Patient>> getAllPatients() {

        List<Patient> patients = patientService.getAllPatients();

        return ResponseEntity.ok(patients);

    }

    @PutMapping("/{id}")

    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @Valid @RequestBody Patient patient) throws ResourceNotFoundException {

        Patient updated = patientService.updatePatient(id, patient);

        return ResponseEntity.ok(updated);

    }

    @DeleteMapping("/{id}")

    public ResponseEntity<Void> deletePatient(@PathVariable Long id) throws ResourceNotFoundException {

        patientService.deletePatient(id);

        return ResponseEntity.noContent().build();

    }

    // Custom Query Endpoints

    @GetMapping("/disease/{disease}")

    public ResponseEntity<List<Patient>> getPatientsByDisease(@PathVariable String disease) {

        List<Patient> patients = patientService.getPatientsByDisease(disease);

        return ResponseEntity.ok(patients);

    }

    @GetMapping("/doctor/{doctorId}")

    public ResponseEntity<List<Patient>> getPatientsByDoctorId(@PathVariable Long doctorId) {

        List<Patient> patients = patientService.getPatientsByDoctorId(doctorId);

        return ResponseEntity.ok(patients);

    }

}
 