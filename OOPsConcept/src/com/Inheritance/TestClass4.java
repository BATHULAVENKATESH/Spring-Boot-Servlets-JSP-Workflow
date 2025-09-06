package com.Inheritance;

public class TestClass4 implements TestInterface1 {

	@Override
	public void method1() {
		// TODO Auto-generated method stub

	}

	public static void main(String[] args) {

		// TestClass4 t20 = new TestInterface1(); we cannot create object for interface

		TestClass4 t20 = new TestClass4();

		t20.method1();
		
	}

}
