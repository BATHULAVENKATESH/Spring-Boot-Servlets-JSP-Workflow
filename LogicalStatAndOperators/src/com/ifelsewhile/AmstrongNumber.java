package com.ifelsewhile;

import java.util.Scanner;

public class AmstrongNumber {

	public static void main(String[] args) {

		int digits = 0;
		int sum = 0;

		Scanner sc = new Scanner(System.in);

		System.out.println("enter number");

		int num = sc.nextInt();

		int n = num;

		while (n > 0) {
			
			digits++;

			n = n / 10;
		}

		int temp = num;

		while (temp > 0) {

			int lastdigit = temp % 10;

			sum = (int) (sum + Math.pow(lastdigit, digits));

			temp = temp / 10;

		}

		if (sum == num) {

			System.out.println("amstrong number");
		}

		else {
			System.out.println("not a amstrong number");
		}

	}

}
