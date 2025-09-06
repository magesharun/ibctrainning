package com.ibc.training.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibc.training.dao.DoctorDAO;
import com.ibc.training.entity.Doctor;
import com.ibc.training.exception.ResourceNotFoundException;

@Service
public class DoctorServiceImpl implements DoctorService {

	@Autowired

    private DoctorDAO doctorRepository;
 
    @Override

    public Doctor createDoctor(Doctor doctor) {

        return doctorRepository.save(doctor);

    }
 
    @Override

    public Doctor getDoctorById(Long id) throws ResourceNotFoundException {

        return doctorRepository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id " + id));

    }
 
    @Override

    public List<Doctor> getAllDoctors() {

        return doctorRepository.findAll();

    }
 
    @Override

    public Doctor updateDoctor(Long id, Doctor doctor) throws ResourceNotFoundException {

        Doctor existing = getDoctorById(id);

        existing.setName(doctor.getName());

        existing.setSpecialization(doctor.getSpecialization());

        existing.setHospital(doctor.getHospital());

        existing.setPatients(doctor.getPatients());

        return doctorRepository.save(existing);

    }
 
    @Override

    public void deleteDoctor(Long id) throws ResourceNotFoundException {

        Doctor existing = getDoctorById(id);

        doctorRepository.delete(existing);

    }
 
    @Override

    public List<Doctor> getDoctorsBySpecialization(String specialization) {

        return doctorRepository.findBySpecialization(specialization);

    }
 
    @Override

    public List<Doctor> getDoctorsByPatientId(Long patientId) {

        return doctorRepository.findDoctorsByPatientId(patientId);

    }
 

}
