package com.example.SpringBootMircoApp01.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringBootMircoApp01.model.Employee;


@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

}
