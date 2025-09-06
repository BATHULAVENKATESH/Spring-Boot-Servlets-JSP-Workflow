package com.ifelsewhile;

import java.util.Scanner;

public class FactorsOfNumber {

	static void factors(int num) {

		if (num < 0) {

			System.out.println("enter valid number");

		} else {

			for (int i = 1; i <= num / 2; i++) {

				if (num % i == 0) {

					System.out.print(i+" ");
				}

			}
		}
		System.out.println(num);

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter number:");

		int num = sc.nextInt();

		factors(num);

//		for (int i = 1; i <= num / 2; i++) {
//
//			if (num % i == 0) {
//
//				System.out.print(" " + i);
//			}
//
//		}

	}

}
