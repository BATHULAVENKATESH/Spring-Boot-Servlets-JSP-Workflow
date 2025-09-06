package com.AdvanceJava.SpringBootApp03.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Laptop implements Computer {

	@Override
	public void show() {
		System.out.println("show lap top details");
		
	}

}
