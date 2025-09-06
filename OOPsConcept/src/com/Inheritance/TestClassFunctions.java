package com.Inheritance;

public class TestClassFunctions {

	// this TestClassFunctions class contains some built in functions. these
	// functions available in Object class(parent class) which is present in Oracle API
	
	// Class Object --> TestClassFunctions

	public static void main(String[] args) throws Throwable {

		TestClassFunctions object = new TestClassFunctions();

		System.out.println(object.getClass());
		System.out.println(object.hashCode());

		System.out.println(object.toString());

		object.finalize();

		System.out.println(object.equals(null));

		System.out.println(object.clone());

	}

}
