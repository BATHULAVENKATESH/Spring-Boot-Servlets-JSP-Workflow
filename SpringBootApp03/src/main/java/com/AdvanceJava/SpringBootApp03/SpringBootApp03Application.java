package com.AdvanceJava.SpringBootApp03;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.AdvanceJava.SpringBootApp03.model.Student;


/*
This annotation is a combination of three annotations:
@Configuration → Defines this class as a configuration class.
@EnableAutoConfiguration → Enables Spring Boot's automatic configuration based on dependencies.
@ComponentScan → Automatically scans for Spring components (like @Component, @Service, @Repository, etc.)
in the same package or sub-packages.
*/

/*
@Configuration:
Marks a class as a configuration class.
It allows us to define Spring Beans using @Bean methods.
Similar to an XML configuration file (applicationContext.xml) but in Java
*/

/*
@EnableAutoConfiguration
Enables Spring Boot’s auto-configuration feature.
Automatically configures beans based on classpath dependencies.
Eliminates the need for manual configuration.

Spring Boot will automatically configure below:
DispatcherServlet for handling HTTP requests.
Embedded Tomcat server.
Spring MVC framework.
Without @EnableAutoConfiguration, we would need to manually configure these components.
*/

/*
@ComponentScan(basePackages = "com.AdvanceJava.SpringBootApp03")
Instructs Spring to scan for components (@Component, @Service, @Repository, @Controller) in the specified package and its sub-packages.
Why is it needed?
Without @ComponentScan, Spring won’t find your beans unless they are explicitly defined in @Configuration classes.
It allows automatic detection and registration of beans.
 */

/*
When You Start the Spring Boot Application:
@SpringBootApplication triggers:
@Configuration → Registers configuration classes.
@EnableAutoConfiguration → Configures necessary components.
@ComponentScan → Scans and registers Spring Beans.
Spring Boot creates beans for detected components (@Component, @Service, etc.).
The ApplicationContext manages these beans.
Your application is ready to use Spring features without extra configuration.
*/

@SpringBootApplication
public class SpringBootApp03Application {

	public static void main(String[] args) {
		
		System.out.println("main method strated !!");
		ApplicationContext context = SpringApplication.run(SpringBootApp03Application.class, args);
		Student st1 = context.getBean(Student.class);
		System.out.println("Student object1 info : ");
		System.out.println(st1.getStudentAge());
		System.out.println(st1.getName());
		st1.display();
		System.out.println("main method ended!! !!");
	}
}
