package com.ibc.training.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibc.training.entity.EmployeeEntity;
import com.ibc.training.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	
	@Autowired

    private EmployeeService employeeService;
 
    @GetMapping

    public List<EmployeeEntity> getAllEmployees() {

        return employeeService.getAllEmployees();

    }
 
    @GetMapping("/{id}")

    public EmployeeEntity getEmployeeById(@PathVariable Long id) {

        return employeeService.getEmployeeById(id);

    }
 
    @PostMapping
    
    public void createEmployee(@RequestBody EmployeeEntity employee) {

        employeeService.saveEmployee(employee);

    }
 
    @PutMapping("/{id}")

    public void updateEmployee(@PathVariable Long id, @RequestBody EmployeeEntity employee) {

        EmployeeEntity existingEmployee = employeeService.getEmployeeById(id);

        if (existingEmployee != null) {

            existingEmployee.setFirstName(employee.getFirstName());

            existingEmployee.setLastName(employee.getLastName());

            existingEmployee.setEmail(employee.getEmail());

            employeeService.saveEmployee(existingEmployee);

        }

    }
 
	 
	
	

}
