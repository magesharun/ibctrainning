package com.ibc.training.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibc.training.dao.HospitalDAO;
import com.ibc.training.entity.Hospital;
import com.ibc.training.exception.ResourceNotFoundException;

@Service
public class HospitalServiceImpl implements HospitalService {

	@Autowired

    private HospitalDAO hospitalRepository;
 
    @Override

    public Hospital createHospital(Hospital hospital) {

        return hospitalRepository.save(hospital);

    }
 
    @Override

    public Hospital getHospitalById(Long id) throws ResourceNotFoundException {

        return hospitalRepository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with id " + id));

    }
 
    @Override

    public List<Hospital> getAllHospitals() {

        return hospitalRepository.findAll();

    }
 
    @Override

    public Hospital updateHospital(Long id, Hospital hospital) throws ResourceNotFoundException {

        Hospital existing = getHospitalById(id);

        existing.setName(hospital.getName());

        existing.setAddress(hospital.getAddress());

        existing.setDoctors(hospital.getDoctors());

        existing.setPatients(hospital.getPatients());

        return hospitalRepository.save(existing);

    }
 
    @Override

    public void deleteHospital(Long id) throws ResourceNotFoundException {

        Hospital existing = getHospitalById(id);

        hospitalRepository.delete(existing);

    }
 
    @Override

    public List<Hospital> getHospitalsByName(String name) {

        return hospitalRepository.findByNameContainingIgnoreCase(name);

    }
 
    @Override

    public List<Hospital> getHospitalsByDoctorId(Long doctorId) {

        return hospitalRepository.findHospitalsByDoctorId(doctorId);

    }
 

}
