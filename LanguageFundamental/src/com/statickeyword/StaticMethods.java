package com.statickeyword;

public class StaticMethods {

	public static void main() {

		// one time we can declare main method globally

		System.out.println("hii");
	}

	static void venky() {

		System.out.print("hlooo");

	}

	public static void main(String[] args) {

		System.out.println("hiii venky");

		main();

	}

}
