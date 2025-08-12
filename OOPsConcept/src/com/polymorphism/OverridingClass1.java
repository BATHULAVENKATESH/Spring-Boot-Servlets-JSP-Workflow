package com.polymorphism;

public class OverridingClass1 {

	public void method1() {

		System.out.println("hi i am method1");

	}
	
	// primitive data type method

	public int method2() {

		System.out.println("hi i am method2");
		return 0;
	}

	// non primitive data types
	
	public Object method3() {
		
		return 0;
	}
	
	// java.lang.Object --> java.lang.Number
	
	public Object method4() {
		
		return 0;
	}
	
	
	
	public Number method5() {
		
		return 0;
	}
	
	
	public int method6() {
		
		return 0;
	}
	
	
	private int method7() {
		
		return 0;	
	}
	
	protected int method8() {
		
		return 0;
	}
	
	int method9() {
		
		return 0;
	}
	
	static int method10() {
		
		System.out.println("method10");
		
		return 0;
	}

	public static void main(String[] args) {

		OverridingClass1 obj1 = new OverridingClass1();

	}

}
