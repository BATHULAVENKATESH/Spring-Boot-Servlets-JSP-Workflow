package com.AdvanceJava.SpringBootApp03.model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/*
@Component
Marks the class as a Spring-managed Bean.
Spring automatically detects and registers this class into the application context.
with the help og @SpringBootApplication annotation 
import org.springframework.stereotype.Component;
Why is it necessary?
Without @Component, Spring won’t manage this class.
If it's not a Spring bean, we have to create objects manually using new Student().
*/


/*
 @Value
Injects a static value into a field.
Comes from:
import org.springframework.beans.factory.annotation.Value;
Why is it necessary?
Instead of manually setting values in constructors, Spring automatically assigns values.

Alternative: Injecting from application.properties
Instead of hard coding values

@Value("${student.age}")
int studentAge;

Define in application.properties:

student.age=21
This makes the application configurable.
*/


/*
@Autowired
Automatically injects a dependency (Spring Bean) at runtime.
Comes from:
import org.springframework.beans.factory.annotation.Autowired;
Why is it necessary?
Without @Autowired, we must manually pass dependencies via constructors or setters.
Spring Boot automatically resolves dependencies and injects beans.
*/

/*
@Qualifier("desktop")
Used when multiple implementations of an interface exist.
Tells Spring which specific bean to inject.
Comes from:
import org.springframework.beans.factory.annotation.Qualifier;
Why is it necessary?
Without @Qualifier("desktop"), Spring won't know which one to 
inject and will throw an error.
 */

/*
How These Annotations Work Together?
@Component → Registers Student as a Spring Bean.
@Value → Injects values into studentAge and name.
@Autowired → Automatically injects Computer dependency.
@Qualifier("desktop") → Specifies that the Desktop bean should be injected.
*/

@Component
public class Student {
	@Value("21")
	int studentAge;
	
	@Value("James")
	String name;
	Computer computer;
	
	public int getStudentAge() {
		return studentAge;
	}
	public void setStudentAge(int studentAge) {
		this.studentAge = studentAge;
	}
	public Computer getComputer() {
		return computer;
	}
	
	@Autowired
	@Qualifier("desktop")
	public void setComputer(Computer computer) {
		this.computer = computer;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void display() {
		getComputer().show();
	}
}
