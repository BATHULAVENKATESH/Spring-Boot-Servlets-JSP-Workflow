package com.Inheritance;

public class TestClass2 extends TestClass1 {
	
	
	void method2() {
		
		System.out.println("hi  i am method2");
	}

	public static void main(String[] args) {
		
		TestClass1 t2 = new TestClass1();
		
		t2.method1();// calling parent class data members using parent class reference inside child class
		
		// t2.method2(); calling child class data members using parent class reference inside child class is not possible
		
		TestClass2 t3 = new TestClass2();
		
		// calling parent class data members using child class reference inside child class
		t3.method2();
		t3.method1();
		
	//	TestClass2 t4 = new TestClass1(); creating child class reference variable using  parent class  is not possible
		
		TestClass1 t4 = new TestClass2(); // creating parent class reference variable using child class is possible
		
		t4.method1(); // but only we can access parent class data members 
		
		TestClass1 t5 = new TestClass1(); // object we can creat any number of times 
		
		TestClass2 t17 = new TestClass3(); // it can possible to create object of this parent class using next child class at this parent class 
		
		t17.method1();
		t17.method2(); // and only we can acccess this class data members and parent class data members but not child class members
	
		

	}

}
