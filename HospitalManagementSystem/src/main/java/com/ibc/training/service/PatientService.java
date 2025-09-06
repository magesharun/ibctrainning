package com.ibc.training.service;

import java.util.List;

import com.ibc.training.entity.Patient;
import com.ibc.training.exception.ResourceNotFoundException;

public interface PatientService  {
	Patient createPatient(Patient patient);
     
    Patient getPatientById(Long id) throws ResourceNotFoundException;

    List<Patient> getAllPatients();

    Patient updatePatient(Long id, Patient patient)throws ResourceNotFoundException;

    void deletePatient(Long id)throws ResourceNotFoundException;
 
    List<Patient> getPatientsByDisease(String disease);

    List<Patient> getPatientsByDoctorId(Long doctorId);
 
     
}
