package com.ibc.training.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ibc.training.entity.Hospital;

@Repository
public interface HospitalDAO extends JpaRepository<Hospital, Long> {
	List<Hospital> findByNameContainingIgnoreCase(String name);    
	@Query("SELECT h FROM Hospital h JOIN h.doctors d WHERE d.id = :doctorId")    
	List<Hospital> findHospitalsByDoctorId(@Param("doctorId") Long doctorId);
}
