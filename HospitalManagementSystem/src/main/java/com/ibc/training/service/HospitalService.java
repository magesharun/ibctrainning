package com.ibc.training.service;

import java.util.List;

import com.ibc.training.entity.Hospital;
import com.ibc.training.exception.ResourceNotFoundException;

public interface HospitalService {
	Hospital createHospital(Hospital hospital);
    Hospital getHospitalById(Long id)throws ResourceNotFoundException;
    List<Hospital> getAllHospitals();
    Hospital updateHospital(Long id, Hospital hospital)throws ResourceNotFoundException;
    void deleteHospital(Long id)throws ResourceNotFoundException;
 
    List<Hospital> getHospitalsByName(String name);
    List<Hospital> getHospitalsByDoctorId(Long doctorId);

}
