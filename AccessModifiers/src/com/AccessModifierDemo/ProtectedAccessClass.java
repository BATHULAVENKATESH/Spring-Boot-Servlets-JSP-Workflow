package com.AccessModifierDemo;

public class ProtectedAccessClass {

	// Illegal modifier for the class ProtectedAccessClass; only public, abstract &
	// final are permitted

	// protected static void main(String[] args) {

	// public class values printing here when we use protected main method

	/*
	 * Static blocks non static blocks Public constructor public method
	 * 
	 */

	protected int value = 12;

	protected void method5() {

		System.out.println("protected method");

	}

	public ProtectedAccessClass() {

		System.out.println("protected constructor");

	}

	{

		System.out.println("non static blocks");
	}

	static {

		// we cannot write static blocks as protected

		System.out.println("static blocks");
	}

	protected interface interfaceClass3 {


		// we cannot write interfaces as protected

	}

	public static void main(String[] args) {

		ProtectedAccessClass object9 = new ProtectedAccessClass();

		// accessing protected data values

		System.out.println(object9.value);

		object9.method5();

	}

	protected class innerclass4 extends ProtectedAccessClass {
		int a;
		int b;

	}

}