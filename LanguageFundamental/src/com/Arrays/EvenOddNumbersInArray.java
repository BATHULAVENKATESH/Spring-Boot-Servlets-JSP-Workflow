package com.Arrays;

public class EvenOddNumbersInArray {
	static double n;

	public static void main(String[] args) {

		String sc = "even numbers:";

		String sv = "odd numbers:";

		int arrr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

		System.out.println("print even and odd numbers from the array");

		for (int i = 0; i < arrr.length; i++) {

			if (arrr[i] % 2 == 0) {

				int n = arrr[i];

				System.out.println(n);

				sc = sc + n + " "; // String Concatenation

			}

			else if (arrr[i] % 2 != 0) {
				int v = arrr[i];

				System.out.println(v);

				sv = sv + v + " "; // String concatenation

			}

		}

		System.out.println(sc);
		System.out.println(sv);

		// Using string we can do even array values at one place and odd array values at
		// one place it can be done through string concatenation with digits and
		// String 

	}
}
