package com.Typesofmethods;

public class TestDemoMethod6 {

	public static void main(String[] args) {
		
		TestDemoMethod6 t = new TestDemoMethod6();
		
		venky();
		
		
		
		
	}
	
	static void venky() {
		
		// calling non static method inside static method
		// need to create object reference 
		
		TestDemoMethod6 tt = new TestDemoMethod6() ;
			
			tt.ram();
		
		
		
		
		System.out.println("the venky");	
		
	}
	
	void ram() {
		
		System.out.println("the ram ");
		
		
	}
		

}
