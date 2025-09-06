package com.AccessModifierDemo;

//we cannot give modifiers to our package

public class PrivateAccessClass {

	// we cannot make our class as private if then below error will occur

	// Illegal modifier for the class PrivateAccessClass; only public, abstract &
	// final are permitted

	private int var1 = 12; // we can make our variables as private

	private void method1() {

		System.out.println("private method");

		// we can make our method as private

	}

	private PrivateAccessClass() {

		// we can make our constructor as private

		System.out.println("private constructor");

	}

	PrivateAccessClass(int a) {

		// this constuctor is necessary for not getting error while creating object for
		// this class in another class

	}

	private interface InnerInterfaceClass {

		// System.out.print("interface"); // error

		// we cannot make our interface as private

	}

	{
		System.out.println("non static blocks");

		// we cannot make non static blocks as private

		// our class modifier is by default our blocks modifiers
	}

	static {
		System.out.println("static blocks");

		// we cannot make our static blocks as private

		// our class modifier is by default our blocks modifiers
	}

	public static void main(String[] args) {

		// we cannot make our class as private but we can make our inner class as
		// private and also we cannot make outside class as private

		PrivateAccessClass privateObject = new PrivateAccessClass();

		privateObject.method1();

		// privateObject.var1=13;

		System.out.println(privateObject.var1 = 13);

	}

	private class PrivateInnerClass {

		// we can make our inner class as private

		private static void main() {

			System.out.println("enter");

		}

	}

}