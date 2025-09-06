package com.ifelsewhile;

public class IfElsewithMethod {

	public static boolean isodd(int num) {

		return num % 2 != 0;
	}

	public static boolean isEven(int num) {

		return num % 2 == 0;

	}

	public static void main(String[] args) {

		if (isEven(4)) {

			System.out.println("is even number");

		}

		if (isodd(5)) {

			System.out.println("is odd number");
		}
	}
}
