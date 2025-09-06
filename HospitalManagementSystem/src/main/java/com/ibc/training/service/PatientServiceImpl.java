package com.ibc.training.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibc.training.dao.PatientDAO;
import com.ibc.training.entity.Patient;
import com.ibc.training.exception.ResourceNotFoundException;

@Service
public class PatientServiceImpl implements PatientService {

	@Autowired
	private PatientDAO patientDAO;
	@Override
	public Patient createPatient(Patient patient) {
		 
		return patientDAO.save(patient);
	}

	@Override
	public Patient getPatientById(Long id) throws ResourceNotFoundException {
		
		return patientDAO.findById(id)     
				.orElseThrow(() -> 
				new ResourceNotFoundException("Patient not found with id " + id));
	}

	@Override
	public List<Patient> getAllPatients() {
		
		return patientDAO.findAll();
	}

	@Override
	public Patient updatePatient(Long id, Patient patient) throws ResourceNotFoundException {
		Patient existing = getPatientById(id);        
		existing.setName(patient.getName());        
		existing.setDisease(patient.getDisease());        
		existing.setEmail(patient.getEmail());        
		existing.setHospital(patient.getHospital());        
		existing.setDoctors(patient.getDoctors());        
		return patientDAO.save(existing);
		 
	}

	@Override
	public void deletePatient(Long id) throws ResourceNotFoundException {
		// TODO Auto-generated method stub
		Patient existing = getPatientById(id);        
	   	patientDAO.delete(existing);

	}

	@Override
	public List<Patient> getPatientsByDisease(String disease) {
		
		return patientDAO.findByDisease(disease);
	}

	@Override
	public List<Patient> getPatientsByDoctorId(Long doctorId) {
		
		return patientDAO.findPatientsByDoctorId(doctorId);
	}

}
