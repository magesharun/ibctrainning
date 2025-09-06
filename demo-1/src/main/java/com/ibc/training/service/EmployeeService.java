package com.ibc.training.service;

import java.util.List;

import com.ibc.training.entity.EmployeeEntity;

public interface EmployeeService {
	
	List<EmployeeEntity> getAllEmployees();
    EmployeeEntity getEmployeeById(Long id);
    void saveEmployee(EmployeeEntity employee);
    void deleteEmployeeById(Long id);

}
