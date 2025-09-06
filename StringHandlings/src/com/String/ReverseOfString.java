package com.String;

// import java.util.Scanner;

public class ReverseOfString {

	public static void main(String[] args) {

	/*	Scanner sc = new Scanner(System.in);

		System.out.println("please enter a string");

		String str = sc.nextLine(); // venky

		String rev = " ";

		for (int i = 0; i < str.length(); i++) {

			char c = str.charAt(i);// ve

			rev = c + rev; // v , e adds at next of v - venky like that
		}
		System.out.println("reverse of a string:" + rev);

		if (str.equalsIgnoreCase(str)) {

			System.out.println("the given string is palindrome!!");
		}

		else {

			System.out.println("the given string is not a palindrome");
		}
		*/

		String venky = "venky";

		String reverse = " ";

		for (int i = 0; i < venky.length(); i++) {

			char c = venky.charAt(i);

			reverse = c + reverse;

		}
		
		System.out.println(reverse);

		if (reverse == venky) {

			System.out.println("palindrome string");
		}

		else {

			System.out.println("not palindrome");
		}

	}

}
