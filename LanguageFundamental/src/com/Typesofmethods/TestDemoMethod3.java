package com.Typesofmethods;

public class TestDemoMethod3 {

	public static void main(String[] args) {
		
		int a = 10;
		
		
	//	Typesofmethods aaa = new Typesofmethods(); creating object using package name error cannot to resolved type
		 
		TestDemoMethod3 v = new TestDemoMethod3();
		
		v.venky();
		
		
		
	}
	
	/// STACK OVER FLOW error.  repeating occur 
	
	void venky() {
		
		 venkatesh();
		 
		 System.out.println("hi venky");
		
	}
	
	void venkatesh() {
		
		venkat();
		
		System.out.println("the venkatesh");
		
		
	}
	
	void venkat() {
		
		venky();
		
		System.out.println("the venkat");
		
		
	}

}
