package com.AccessModifierDemo;

public class PublicAccessClass {

     public int venky = 269;

	 public String name = "Virat Kohli";

	// we can make our variable as public

	public void method4() {
		
		// we can make our method as public

		System.out.println("public method");
		
	}

	public PublicAccessClass() {
		
	  // we can write our constructor as public constructor

		System.out.println("Public constructor");
	}

	public class innerClass {
		
		// we can make innerclasses as public

	}

	{
		// blocks we cannot write as public
		System.out.println("non static blocks");
	}

	static {

		// we cannot make blocks as public
		System.out.println("Static blocks");
	}

	public static void main(String[] args) {
		
		PublicAccessClass object4 = new PublicAccessClass();
		
		System.out.println(object4.venky); // we can access public data values
		
		object4.method4();
		
		
	

	}

}