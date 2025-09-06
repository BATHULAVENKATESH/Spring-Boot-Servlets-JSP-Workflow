package com.Constructors;

public class ObjectCreationAnywhere {
	
	static  ObjectCreationAnywhere vs = new ObjectCreationAnywhere();
	
	int i = 10;
	
	static void m1(){
		
		vs.m3();
		vs.i=19;
		
		System.out.println("venky");
		
	}
	
	void m3() {
		
		System.out.println("virat");
	}
	
	 void m2() {
		
		m1();

	}
	 
	 

	public static void main(String[] args) {
		
		vs.m2();
		
		

	}

}
