package com.Inheritance;

public class InheritanceClass3 {
	
	int method3() {
		
		System.out.println("hi i am method3");
		
		return 0;
	}

	public static void main(String[] args) {
		
		InheritanceClass1 obj1 = new InheritanceClass1();
		
		InheritanceClass3 obj3 = new InheritanceClass3();
		
	//	obj3.method1(); // calling childclass method with parent class object reference is not possible
		
		obj1.method1(); // calling the method1 with same class object reference
		
		obj3.method3(); // calling the method which was present in the same class with same class object reference
		
		
		
	   
		
		
		
		
	}

}
