package com.Inheritance;

public class TestClass1 {
	
	// TestClass1 also having inheritance which was extends from object class . it contains some methods also ex: finalise etc..

	void method1() {
		
		System.out.println("Hi i am method1");
	}
	
	
	
	public static void main(String[] args) throws Throwable {
		
		TestClass1 t1 = new TestClass1();
		
		t1.method1();
		
		TestClass1 t18 = new TestClass2(); // we can creat parent class object at this class parent class using child classf
		
		t18.method1(); // only we can access this class data members not child class (TestClass2) data members
		
		TestClass1 t19 = new TestClass3();
		
		t19.method1(); // same like above
		
		
		
	}

}
