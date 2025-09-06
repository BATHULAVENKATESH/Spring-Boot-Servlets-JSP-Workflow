package com.AdvanceJava.SpringBootExmple01.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.AdvanceJava.SpringBootExmple01.model.Employee;

@RestController
@RequestMapping
public class EmployeeConntroller {
	
	@GetMapping
	public String hello() {
		
		return "hi namaskar";
	}
	
	@PostMapping("employee/create")
	@ResponseStatus(HttpStatus.CREATED)
	String createEmp(@RequestBody Employee emp) {
		return "Successfully Created !";
	}

	

}
