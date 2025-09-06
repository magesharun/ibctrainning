package com.ibc.training.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibc.training.dao.EmployeeRepository;
import com.ibc.training.entity.EmployeeEntity;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired    
	private EmployeeRepository employeeRepository;
	@Override
	public List<EmployeeEntity> getAllEmployees() {
		
		return employeeRepository.findAll();
	}

	@Override
	public EmployeeEntity getEmployeeById(Long id) {
		Optional<EmployeeEntity> optional = employeeRepository.findById(id);
		return optional.orElse(null);
	}

	@Override
	public void saveEmployee(EmployeeEntity employee) {
		employeeRepository.save(employee);

	}

	@Override
	public void deleteEmployeeById(Long id) {
		employeeRepository.deleteById(id);

	}

}
