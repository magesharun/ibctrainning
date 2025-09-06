package com.ibc.training.service;

import java.util.List;

import com.ibc.training.entity.Doctor;
import com.ibc.training.exception.ResourceNotFoundException;

public interface DoctorService {
	Doctor createDoctor(Doctor doctor);
    Doctor getDoctorById(Long id)throws ResourceNotFoundException;
    List<Doctor> getAllDoctors();
    Doctor updateDoctor(Long id, Doctor doctor)throws ResourceNotFoundException ;
    void deleteDoctor(Long id)throws ResourceNotFoundException;
 
    List<Doctor> getDoctorsBySpecialization(String specialization);
    List<Doctor> getDoctorsByPatientId(Long patientId);

}
