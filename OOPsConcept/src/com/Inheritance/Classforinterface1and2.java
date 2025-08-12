package com.Inheritance;

public class Classforinterface1and2 implements Interface1, Interface2{

	public static void main(String[] args) {
		
		Interface2	 obj = new Classforinterface1and2();
		
		obj.method1();
		obj.method2();

	}

	@Override
	public void method2() {
		System.out.println("method2");
		
	}

	@Override
	public void method1() {
		
		System.out.println("method1");
		
	}
}
