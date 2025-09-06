package com.AdvanceJava.SpringAllo01;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");
		ApplicationContext cnx = new ClassPathXmlApplicationContext("beans.xml");

		Employee emp1 = (Employee) cnx.getBean("emp1");
		System.out.println("this is emp id:" + emp1.getEid());
		System.out.println("this is emp id:" + emp1.getEmpName());

		Employee emp2 = (Employee) cnx.getBean("emp2");
		System.out.println("this is emp id:" + emp2.getEid());
		System.out.println("this is emp id:" + emp2.getEmpName());

		Employee emp3 = (Employee) cnx.getBean("emp3");
		System.out.println("this is emp id:" + emp3.getEid());
		System.out.println("this is emp id:" + emp3.getEmpName());
		
		System.out.println("--------one args constructor----------");
		Employee emp5 = (Employee) cnx.getBean("emp5");
		emp5.supply();
	
	    System.out.println("----two args constructor------------");	
		Employee emp4 = (Employee) cnx.getBean("emp4");
		emp4.Display();
		
	}
}
