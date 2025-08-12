package com.Inheritance;

public class TestClass3 extends TestClass2 {

	// Multilevel inheritance TestClass1 --> TestClass2 --> TestClass3

	void method3() {

		System.out.println("hi i am method3");
	}

	public static void main(String[] args) {

		TestClass3 t5 = new TestClass3();

		t5.method1();
		
		t5.method2();
		
		t5.method3();
		
		TestClass2 t6 = new TestClass2();
		
		t6.method1();
		
		t6.method2();
		
		TestClass1 t7 = new TestClass1();
		
		t7.method1();
		
		
		
		TestClass1 t8 = new TestClass3();
		
		TestClass2 t9 = new TestClass3();
		
		TestClass3 t09 = new TestClass3();
	  	
		
	//	TestClass3 t10 = new TestClass1(); not possible
		
	//	TestClass3 t11 = new TestClass2(); not possible
		
		TestClass3 t12 = new TestClass3();
		
		
		TestClass2 t13 = new TestClass3();
		
		TestClass1 t14 = new TestClass2();
		
		TestClass2 t15 = new TestClass3();
		
		// parent always at right side , child always at left side to create an object of classes 
		

	}

}
