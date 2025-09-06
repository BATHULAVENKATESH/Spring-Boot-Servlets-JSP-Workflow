package com.Typesofmethods;

public class TestdemoMethod1 {

	public static void main(String[] args) {

		int a = 10;

		System.out.println(a);

		TestdemoMethod1 t = new TestdemoMethod1();

		t.venky();

	}

	void venky() {

		System.out.println("method 1");
		ram();

	}

	void ram() {

		System.out.println("method 2");
		suresh();
	}

	void suresh() {

		System.out.println("method 3");

		// calling our method which is already called us
		venky(); // Stack overflow error

		ram(); // runtime stack over flow error
	}

}
