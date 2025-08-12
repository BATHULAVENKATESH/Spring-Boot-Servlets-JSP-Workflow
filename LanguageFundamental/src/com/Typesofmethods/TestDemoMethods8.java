package com.Typesofmethods;

public class TestDemoMethods8 {

	public static void main(String[] args) {

		char a = 65;

		System.out.println(a);

		TestDemoMethods8 tt = new TestDemoMethods8();

		tt.venky();

		krish('A', 'B');

		krish('C', 'B');

		// CHARACTER arguments method don't accept ASCII code values

		krish('\u0078', '\uffff'); // accepts unicodes from \u0000 to \uffff

	}

	void venky() {

		System.out.println("the value");

	}

	static void krish(char a, char b) {

		// krish(a,b);

		System.out.println(a + " " + b);
	}

}
