package com.Constructors;

public class ConstructorDemo1 {

	int a; // output 0 due to default constructor

	float y; // output 0.0 due to default constructor

	public static void main(String[] args) {

		ConstructorDemo1 vv = new ConstructorDemo1(); // default constructor

		System.out.println(vv.a);

		System.out.println(vv.y);

		// if we does not define constructor jvm provides default constructor which is
		// present during object creation statement
		
		// it will gives us default values of fields/instance variables according to their data types

		// then why we need instance blocks ?? these are also called when we create
		// object ??
	}

}
