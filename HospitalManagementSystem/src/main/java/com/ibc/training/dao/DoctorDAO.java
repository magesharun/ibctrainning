package com.ibc.training.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ibc.training.entity.Doctor;

@Repository
public interface DoctorDAO extends JpaRepository<Doctor, Long> {
	List<Doctor> findBySpecialization(String specialization);    
	@Query("SELECT d FROM Doctor d JOIN d.patients p WHERE p.id = :patientId")    
	List<Doctor> findDoctorsByPatientId(@Param("patientId") Long patientId);
}
