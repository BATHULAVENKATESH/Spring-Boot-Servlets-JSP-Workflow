package com.Typesofmethods;

public class TestDemoMethod4 {

	public static void main(String[] args) {

		TestDemoMethod4 b = new TestDemoMethod4();

		b.vcube(); // calling non static method

		vss(); // calling static

	}

	void vcube() {

		vss(); // calling static method inside non static method

		// String[] s = { "venky", "vcc" };

		// main(s); // calling main method inside the static method.

		// StackOverflowError

		System.out.println("the vcube");

	}

	static void vss() {

		System.out.println("the vss");

	}

}
