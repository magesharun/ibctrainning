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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ibc.training.entity.Hospital;
import com.ibc.training.exception.ResourceNotFoundException;
import com.ibc.training.service.HospitalService;

import jakarta.validation.Valid;

@RestController

@RequestMapping("/api/hospitals")

@Validated

public class HospitalController {
 
    @Autowired

    private HospitalService hospitalService;
 
    @PostMapping

    public ResponseEntity<Hospital> createHospital(@Valid @RequestBody Hospital hospital) {

        Hospital created = hospitalService.createHospital(hospital);

        return ResponseEntity.ok(created);

    }
 
    @GetMapping("/{id}")

    public ResponseEntity<Hospital> getHospitalById(@PathVariable Long id) throws ResourceNotFoundException {

        Hospital hospital = hospitalService.getHospitalById(id);

        return ResponseEntity.ok(hospital);

    }
 
    @GetMapping

    public ResponseEntity<List<Hospital>> getAllHospitals() {

        List<Hospital> hospitals = hospitalService.getAllHospitals();

        return ResponseEntity.ok(hospitals);

    }
 
    @PutMapping("/{id}")

    public ResponseEntity<Hospital> updateHospital(@PathVariable Long id, @Valid @RequestBody Hospital hospital) throws ResourceNotFoundException {

        Hospital updated = hospitalService.updateHospital(id, hospital);

        return ResponseEntity.ok(updated);

    }
 
    @DeleteMapping("/{id}")

    public ResponseEntity<Void> deleteHospital(@PathVariable Long id) throws ResourceNotFoundException {

        hospitalService.deleteHospital(id);

        return ResponseEntity.noContent().build();

    }
 
    // Custom Query Endpoints
 
    @GetMapping("/search")

    public ResponseEntity<List<Hospital>> getHospitalsByName(@RequestParam String name) {

        List<Hospital> hospitals = hospitalService.getHospitalsByName(name);

        return ResponseEntity.ok(hospitals);

    }
 
    @GetMapping("/doctor/{doctorId}")

    public ResponseEntity<List<Hospital>> getHospitalsByDoctorId(@PathVariable Long doctorId) {

        List<Hospital> hospitals = hospitalService.getHospitalsByDoctorId(doctorId);

        return ResponseEntity.ok(hospitals);

    }

}
 
