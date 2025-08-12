package com.polymorphism;

public class OverloadingClass2 extends OverloadingClass1 {

	public int method1() {
		
		System.out.println("first time loading");

		return 0;
	}
	
	public int method1(int a) {
		
		System.out.println("snd time loading");
		
		return 0;
	}
	
	public int method1(int a, int b) {
		
		System.out.println("third time loading");
		
		return 0;
		
	}
	
	public int method1(int a, int b, int c) {
		
		System.out.println("fourth time loading");
		
		return 0;
	}

	public static void main(String[] args) {
		
		OverloadingClass2 obj = new OverloadingClass2();
		
		obj.method1();
		
		obj.method1(5);
		
		obj.method1(4,6);
		
		obj.method1(6, 7, 8);
		
		obj.method();

	}

}
