package com.AdvanceJava.SpringBootApp02.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AdvanceJava.SpringBootApp02.model.Student;

/* Spring Boot and Spring Framework identify a class as a controller based on the annotations applied to the class. 
Specifically, the annotation @RestController (or @Controller for web MVC) tells 
Spring that this class should handle HTTP requests. */


/*@RestController:
A Spring Boot annotation that marks this class as a REST API controller.
It combines @Controller and @ResponseBody, 
ensuring that all methods return JSON or other serialized data directly.
*/

/*What is a REST API?
  A REST API (Representational State Transfer Application Programming Interface) 
   is a standardized way for applications to communicate over the web using the principles of REST architecture.
   It allows clients (like web browsers, mobile apps, or other systems) to interact with a server to create, read, update, or delete data
  (CRUD operations) through HTTP protocols. */
 
/*Spring Boot applications come with an embedded server (such as Tomcat, Jetty, or Undertow) built into the application. This means:
You don’t need to separately install or configure a web server.
When you run your Spring Boot application, the embedded server starts automatically and hosts your application.
By default, Spring Boot uses the Apache Tomcat server (an HTTP web server and servlet container)
*/

/*@Controller
@Controller is a Spring MVC annotation that marks a class as a Spring MVC Controller.
It is used to handle HTTP requests and map them to specific handler methods.

Key Points:
It is typically used in web applications where the goal is to return views (e.g., HTML, JSP pages) to the user.
Methods in a @Controller class typically return view names (e.g., "home", "login"), which are resolved by a ViewResolver.
*/

/*@ResponseBody
@ResponseBody is an annotation that tells Spring to write the method's return value directly to the HTTP response body (instead of resolving a view).
Key Points:
Used when you want to return data, such as JSON, XML, or plain text, rather than a view.
Automatically serializes objects into JSON or XML (depending on the Accept header of the HTTP request) using the Jackson library (or another configured converter).
*/

/* @RestController
@RestController is a specialized version of @Controller that combines the functionality of:
@Controller
@ResponseBody
Key Points:
Any class annotated with @RestController is automatically treated as a controller where all methods return data directly to the HTTP response body.
You don’t need to add @ResponseBody to each method explicitly.
It is typically used in RESTful APIs to return JSON or XML responses
*/

/*When to Use Which?
Use @Controller:
When building traditional web applications that return views (e.g., JSP, Thymeleaf, or HTML files).
If you only need to handle certain methods with @ResponseBody.
Use @RestController:

When building RESTful web services or APIs.
If all or most of your methods return data (e.g., JSON, XML) instead of views.
 */

@RestController
public class StudentController {

	@GetMapping("/")
	public String hello() {

		return "hello this is spring boot";
	}

	@GetMapping("/students")
	public List<Student> getStudentList() {

		List<Student> studentList = new ArrayList<>();

		studentList.add(new Student(1, "Pavan", 21));
		studentList.add(new Student(2, "Tarun", 22));
		studentList.add(new Student(3, "Karthik", 20));
		studentList.add(new Student(4, "Sandeep", 21));
		studentList.add(new Student(5, "Raju", 19));

		return studentList;

	}

	@GetMapping("/student")
	public Student getStudent() {
		return new Student(1, "Pavan", 21);
	}

	//localhost:8080/fewStudents
	
	@GetMapping("/fewStudents")
	public List<Student> getStudentfew() {
		List<Student> listOfStudents = new ArrayList<>();
		listOfStudents.add(new Student(1, "Pavan", 21));
		listOfStudents.add(new Student(2, "Virat", 56));
		return listOfStudents;
	}

}
