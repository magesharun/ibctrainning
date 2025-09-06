package com.ibc.training.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ibc.training.entity.Patient;
@Repository
public interface PatientDAO extends JpaRepository<Patient, Long> {
	List<Patient> findByDisease(String disease);    
	@Query("SELECT p FROM Patient p JOIN p.doctors d WHERE d.id = :doctorId")  
	List<Patient> findPatientsByDoctorId(@Param("doctorId") Long doctorId);
}
