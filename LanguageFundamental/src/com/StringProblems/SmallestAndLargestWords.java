package com.StringProblems;

public class SmallestAndLargestWords {

	public static void main(String[] args) {

		String str = "Java Programming Languages";

		String[] words = str.split(" ");

		String smallest = words[0];

		String largest = words[0];

		for (String word : words) {

			if (word.length() < smallest.length()) {

				smallest = word;
			}

			if (word.length() > largest.length()) {

				largest = word;
			}

		}

		System.out.println("Largest is  " +largest);
		System.out.println("Smalllest is  " + smallest);

	}

}
