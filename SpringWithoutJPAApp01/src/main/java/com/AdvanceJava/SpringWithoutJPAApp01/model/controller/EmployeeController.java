package com.AdvanceJava.SpringWithoutJPAApp01.model.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.AdvanceJava.SpringWithoutJPAApp01.model.Employee;

@RestController
@RequestMapping("api/v1")
//http://localhost:8080/api/v1
public class EmployeeController {

	// default loading
	@GetMapping
	String hello() {
		System.out.println("hii");
		return "Hello Spring boot without JPA";
	}

	@PostMapping("employee/create")
	@ResponseStatus(HttpStatus.CREATED)
	// http://localhost:8080/api/v1/employee/create
	String createEmp(@RequestBody Employee emp) {
		return "Successfully Created !";
	}

	@PutMapping("employee/{eid}/update")
	@ResponseBody
	Employee updateEmp(@RequestBody Employee emp, @PathVariable int eid) {
		return emp;
	}

	//http://localhost:8080/api/v1/employee/1/John/Doe/50000.0
	@GetMapping("employees/{eid}/{fname}/{lname}/{sal}")
	public Employee getEmployeeByPathVariable(@PathVariable int eid, @PathVariable String fname,
			@PathVariable String lname, @PathVariable double sal) {
		return new Employee(eid, fname, lname, sal);
	}
	
	//http://localhost:8080/api/v1/employee/1/John/Doe/50000.0
	@GetMapping("employee/{eid}/{fname}/{lname}/{sal}")
	public Employee getReqById(@PathVariable int eid, @PathVariable String fname, @PathVariable String lname,
			@PathVariable double sal) {
		return new Employee(eid, fname, lname, sal);
	}
	
	//http://localhost:8080/api/v1/employee/infor?eid=1&fname=venky&lname=gg&sal=7890.6
	@GetMapping("employees/info")
	Employee getEmployeeByRequestParam(@RequestParam int eid, @RequestParam String fname, @RequestParam String lname,
			@RequestParam double sal) {
		return new Employee(eid, fname, lname, sal);
	}
	
	@GetMapping("employee/infor")
	Employee getEmployeeByReqParam(@RequestParam int eid, @RequestParam String fname, @RequestParam String lname, @RequestParam double sal) {
		
		return new Employee(eid, fname, lname, sal);
	}

	
	@GetMapping("employee/List")
	public List<Employee> getEmpList(){
	List<Employee> empList = new ArrayList<>();
	
	empList.add(new Employee(1,"v","g",56.99));
	empList.add(new Employee(1,"r","t",56.9));
	empList.add(new Employee(1,"g","l",5.99));
	empList.add(new Employee(1,"h","k",6.99));
	return empList;
	}
	
	@DeleteMapping("employee/{eid}/delete")
	String deleteEmployee(@PathVariable int eid) {
		return "Deleted Successfully  ";
	}



}
