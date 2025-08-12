package com.Inheritance;

public class InheritanceClass2 {

	int method2() {
		
		System.out.println("hi i am method2");

		return 0;

	}

	public static void main(String[] args) {
		
		InheritanceClass2 obj2 = new InheritanceClass2();
		
		obj2.method2();
		
		InheritanceClass1 obj1 = new InheritanceClass1();
		
		obj1.method1();
		
		

	}

}
