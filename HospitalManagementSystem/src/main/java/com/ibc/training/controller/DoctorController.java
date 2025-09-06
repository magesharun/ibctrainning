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

import com.ibc.training.entity.Doctor;
import com.ibc.training.exception.ResourceNotFoundException;
import com.ibc.training.service.DoctorService;


@RestController
	@RequestMapping("/api/doctors")
	@Validated
	public class DoctorController {
	 
	    @Autowired
	    private DoctorService doctorService;
	 
	    @PostMapping
	    public ResponseEntity<Doctor> createDoctor(@Validated @RequestBody Doctor doctor) {
	        Doctor created = doctorService.createDoctor(doctor);
	        return ResponseEntity.ok(created);
	    }
	 
	    @GetMapping("/{id}")
	    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) throws ResourceNotFoundException {
	        Doctor doctor = doctorService.getDoctorById(id);
	        return ResponseEntity.ok(doctor);
	    }
	 
	    @GetMapping
	    public ResponseEntity<List<Doctor>> getAllDoctors() {
	        List<Doctor> doctors = doctorService.getAllDoctors();
	        return ResponseEntity.ok(doctors);
	    }
	 
	    @PutMapping("/{id}")
	    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @Validated @RequestBody Doctor doctor) throws ResourceNotFoundException {
	        Doctor updated = doctorService.updateDoctor(id, doctor);
	        return ResponseEntity.ok(updated);
	    }
	 
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) throws ResourceNotFoundException {
	        doctorService.deleteDoctor(id);
	        return ResponseEntity.noContent().build();
	    }
	 
	    // Custom Query Endpoints
	 
	    @GetMapping("/specialization/{specialization}")
	    public ResponseEntity<List<Doctor>> getDoctorsBySpecialization(@PathVariable String specialization) {
	        List<Doctor> doctors = doctorService.getDoctorsBySpecialization(specialization);
	        return ResponseEntity.ok(doctors);
	    }
	 
	    @GetMapping("/patient/{patientId}")
	    public ResponseEntity<List<Doctor>> getDoctorsByPatientId(@PathVariable Long patientId) {
	        List<Doctor> doctors = doctorService.getDoctorsByPatientId(patientId);
	        return ResponseEntity.ok(doctors );
	    }
	}


