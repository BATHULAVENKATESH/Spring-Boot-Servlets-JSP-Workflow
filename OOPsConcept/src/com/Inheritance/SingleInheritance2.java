package com.Inheritance;

public class SingleInheritance2 extends SingleInheritance1 {

	void method2() {

		System.out.println("hi i am method2");

	}

	public static void main(String[] args) {

		SingleInheritance2 t23 = new SingleInheritance2();

		//single inheritance

		t23.method1();

		t23.method2();

	}

}
