package com.ifelsewhile;

public class IfelseStatementTheory {

	public static void main(String[] args) {

		// if statement can only accept atleast one relational operator then only it
		// will check the condition inside if statement
		// java can also automatically recognize character values without initialization

		// first any arthamatic operator cannot accept we need to give our first
		// operator as relational operator ex: <+ accept , +> cannot accept

		if (6 < 7) {

			// java automatically recognize integer values inside if

			System.out.println("true");

		} else {

			System.out.println("false");

		}

		if ("a" == "b") {

			// java can also automatically recognize string values

			System.out.print("true");

		}

		else {

			System.out.print("false");

		}

		if ('b' > 'a') {

			// java can also automatically recognize character values without initialization

			// Characters in Java are essentially integers representing Unicode values, so
			// you can compare them directly.

			System.out.println("true");

		}

		if (6.7 > 6) {

			// java if statement automatically recognize boolean values without
			// initialization

			System.out.println("true");

		}

		if (true) {

			// A boolean value can be directly used in an if statement
			System.out.println("true");
		}

		String str = "7";

		// Object reference use

		if (str.equals("7")) {

			// Although you can’t use relational operators directly with objects like
			// String, you can use methods like equals, compareTo, or check for null.

			System.out.println("true");
		}

		String string = "venky";

		if (string == "venky") {

			System.out.println("venky is true");

		}

		int a = 8;
		int c = 45;

		int b = 12;

		// Logical Expressions: You can combine multiple boolean expressions using
		// logical operators

		if (a < c && a < b) {

			System.out.println("boolean exp true");

		}

	}

}
