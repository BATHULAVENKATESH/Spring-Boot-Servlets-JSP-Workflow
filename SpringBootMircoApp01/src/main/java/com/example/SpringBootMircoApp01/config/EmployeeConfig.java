package com.example.SpringBootMircoApp01.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class EmployeeConfig {
	
	@Bean
	public ModelMapper employeeBean() {
		
		return new ModelMapper();
	}

}
