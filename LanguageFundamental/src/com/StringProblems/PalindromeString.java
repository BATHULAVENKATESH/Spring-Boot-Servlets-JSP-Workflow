package com.StringProblems;

import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String");

		String str = sc.nextLine().toLowerCase();

		String str2 = "";

		for (int i = str.length() - 1; i >= 0; i--) {

			str2 = str2 + str.charAt(i);

		}

		if (str2.equals(str)) {
			System.out.println("It is palindrome");
			
		} else {
			System.out.println("It is not Plindrome");
		}
	}

}
