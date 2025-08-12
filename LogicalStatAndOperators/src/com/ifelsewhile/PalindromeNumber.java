package com.ifelsewhile;

import java.util.Scanner;

public class PalindromeNumber {

	static boolean palindrome(int num) {

		boolean flage = false;

		int temp = num;

		int original_num = 0;

		while (num != 0) {

			original_num = original_num * 10 + num % 10;

			num = num / 10;

		}

		if (original_num == temp) {

			flage = true;

		}
		return flage;

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter number");

		int num = sc.nextInt();

		boolean status = palindrome(num);

		if (status) {

			System.out.println("number is  a palindrome");
		} else {

			System.out.println("number is not a palindrome");
		}

	}

}
