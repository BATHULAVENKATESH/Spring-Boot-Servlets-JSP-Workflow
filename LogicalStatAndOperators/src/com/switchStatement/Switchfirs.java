package com.switchStatement;

import java.util.Scanner;

public class Switchfirs {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// System.out.println("enter the number");

		System.out.println("enter num1");

		int num1 = sc.nextInt();

		// System.out.println("enter num1");

		System.out.println("enter num2");

		int num2 = sc.nextInt();

		// System.out.println("enter num2");

		System.out.println("enter operator");

		String operators = sc.next();

		// System.out.println("enter operator");

		int result = 0;

		switch (operators) {

		case "+":

			result = num1 + num2;

			System.out.println("sum is:" + result);
			break;

		case "-":

			result = num1 - num2;

			System.out.println("negative num is:" + result);
			break;

		case "*":

			result = num1 * num2;

			System.out.println("multiply is:" + result);
			break;

		case "/":

			result = num1 / num2;

			System.out.println("divisible value is:" + result);
			break;

		case "%":

			result = num1 % num2;

			System.out.println("percentile value:" + result);

			// return result; return cannot support
			break;

		default:

			System.out.println("invalid input");

			result = 0;

		}

	}

}
