package com.Typesofmethods;

public class TestDemoThisKeywordUsageMethod {
	
	 int x;
	
	 void venky(int x) {
		 
		
		 this.x=x; // this keyword usage one also called -predefined reference variable
		 
		 System.out.println(x);
	
	}
	
	 void venky1() {
		 
		 System.out.println(x);
	 }
	
	

	public static void main(String[] args) {
		
		TestDemoThisKeywordUsageMethod bb = new TestDemoThisKeywordUsageMethod();
		
		bb.venky(8);
		
		bb.venky1();
		
	}

}
