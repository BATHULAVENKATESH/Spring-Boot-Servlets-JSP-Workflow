package com.Inheritance;

public class InheritanceClass1 {

	public void method1() {
		System.out.println("hi i am method1");

	}

	public static void main(String[] args) {

		InheritanceClass1 obj1 = new InheritanceClass1();

		obj1.method1();

		// calling another method properties inside this method is only possible with
		// creating object reference with that class

		// if we have 100 classes and then we have to create 100 objects if we want to
		// access those 100 claases properties here .. hence it takes more time so for
		// this drawback we have to go with inheritance cooncept

		InheritanceClass2 obj2 = new InheritanceClass2();

		obj2.method2();

	}

}
