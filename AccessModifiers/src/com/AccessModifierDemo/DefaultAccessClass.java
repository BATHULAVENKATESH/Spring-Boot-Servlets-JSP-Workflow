package com.AccessModifierDemo;

class DefaultAccessClass {

	int a = 13; // default variables

	String str = " ";

	// NOTE:- we can print our values only inside the mathods and we cannot use
	// system.out.print ouside method. note: main is also method

	void method2(int a) { // default methods

		System.out.println("Default Method");


	}

	DefaultAccessClass() { // default constructors

		System.out.println("Default Constructor");
		
	}

	{
		// we can make our non static blocks as default

		// blocks my default class modifier only

		System.out.println("non static block");
	}

	static {

		// blocks by default class access modifier

		System.out.println("static block");
	}

	interface interfaceClass {

		// we can write our interface as default

	}

	public static void main(String[] args) {

		DefaultAccessClass object2 = new DefaultAccessClass();

		// we can access default data (variables , methods, constructors )

		System.out.println(object2.a);

		object2.method2(10);

	}

	class innerClass extends DefaultAccessClass {

		// we can make my inner class as default

		public static void main(String[] args) {

			System.out.print("enter number");
		}

	}

}



