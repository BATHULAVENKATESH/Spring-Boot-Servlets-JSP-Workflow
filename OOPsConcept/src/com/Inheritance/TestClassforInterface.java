package com.Inheritance;

public class TestClassforInterface implements TestInterface3{
	
	// multilevel interface 

	@Override
	public void method2() {
		System.out.println("hi i am method2");
	}

	@Override
	public void method3() {
		
		System.out.println("hi i am method3");
		
	}
	
	public static void main(String[] args) {
		
		TestClassforInterface t21 = new TestClassforInterface();
		
		// we can get total data members of two parent interfaces
		
		t21.method2();
		
		t21.method3();
		
		//TestClassforInterface t22 = new TestInterface3(); we cannot involve interface into object creation directly or indirectly
		
		
	}

}
