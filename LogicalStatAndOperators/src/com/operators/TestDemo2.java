package com.operators;

public class TestDemo2 {

	int a = 10;

	int b = 12;

	int c = a + b;

	public static void main(String[] args) {
		// Compound
		int n1 = 100;
		int n2 = 200;
		int result;
		int max;

		result = (n1 != 0 && n2 != 0) ? (n1 + n2) : n1;
		// ternary operator

		System.out.println(result);

		max = n1 > n2 ? n1 : n2;

		System.out.println("max values from Given two values : " + max);

		int x = 5;
		System.out.println(x + 4.5);// 9.5

		// x = x + 4.5; // error if without compount operators

		x += 4.5;// x = x+ 4.5 // no error if we use compount operator
		System.out.println(x);// 9
	}
}
