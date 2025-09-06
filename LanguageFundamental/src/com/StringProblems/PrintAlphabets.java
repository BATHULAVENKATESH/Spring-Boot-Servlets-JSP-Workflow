package com.StringProblems;

public class PrintAlphabets {

	public static void main(String[] args) {

		char ch[] = new char[26];

		for (int i = 0; i < 26; i++) {

// 'a' is a character literal, but it's also just a number in memory — ASCII value 97.			
			ch[i] = (char) ('a' + i);
		}

		for (char c : ch) {

			System.out.print(c + " ");

		}
		

	}

}
// Output: a b c d e f g h i j k l m n o p q r s t u v w x y z