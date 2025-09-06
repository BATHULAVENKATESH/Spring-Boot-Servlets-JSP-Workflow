package com.AdvanceJava.SpringBootApp03.model;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

/*
 after spring creates spring beans with help of @SpringBootApplications annotation then
 it can identifies using @component annotations
 */

/*
What Is @Primary?
@Primary
It tells Spring that this bean should be the default 
if multiple implementations exist
 */

@Component
@Primary
public class Desktop implements Computer {

	public void show() {
		System.out.println("show desktop details !");
	}

}
