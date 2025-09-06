package com.example.SpringBootMircoApp01.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringBootMircoApp01.model.Employee;
import com.example.SpringBootMircoApp01.repo.EmployeeRepo;
import com.example.SpringBootMircoApp01.response.EmployeeResponse;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepo employeeRepo;

	@Autowired
	ModelMapper mapper;

/*	public EmployeeResponse getEmployeeById(int id) {

		Optional<Employee> employee = employeeRepo.findById(id);

		EmployeeResponse employeeResponse = mapper.map(employee, EmployeeResponse.class);
		
		return employeeResponse;

	} */
	
	public EmployeeResponse getEmployeeById(int id) {
		
	    Employee employee = employeeRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));
	    
	    return mapper.map(employee, EmployeeResponse.class);
	}

	
}
