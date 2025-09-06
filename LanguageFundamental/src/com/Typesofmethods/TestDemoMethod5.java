package com.Typesofmethods;

public class TestDemoMethod5 {

	public static void main(String[] args) {

		TestDemoMethod5 rr = new TestDemoMethod5();

		rr.addition(1);

		rr.example1("venky", "suresh");

	}

	void addition(int a) {

		// inside every method local variable to that method need to be initialized at least 0 value

		int b = 2; // you have to get the value through arguments or initialized inside method

		int c = a + b;

		System.out.println(c);
	}

	void example1(String s, String b) {

		String c = s + b;

		System.out.println(c);

	}

}
