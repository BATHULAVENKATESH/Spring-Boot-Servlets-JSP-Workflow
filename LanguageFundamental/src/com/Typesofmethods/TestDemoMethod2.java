package com.Typesofmethods;

public class TestDemoMethod2 {

	public static void main(String[] args) {
		
		venky(); // calling static method 
		
		TestDemoMethod2 t= new TestDemoMethod2();
		
		t.suresh(); // calling non static methods using reference variable 
		
		
	}
	
	void suresh() {
		
		venky(); // we can access static methods inside the non static methods
		
		System.out.println("suresh method");
	}
	
	static void venky() {
		
		
		System.out.println("static method");
		
		
		
		// suresh(); // we cannot access non static methods inside the static methods
		
		
	}

}
