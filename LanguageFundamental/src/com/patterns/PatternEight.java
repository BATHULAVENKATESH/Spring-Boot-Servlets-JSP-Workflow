package com.patterns;

public class PatternEight {

	public static void main(String[] args) {

		int i, j;

		char ch = 'A';

		for (i = 1; i <= 5; i++) {

			for (j = 1; j <= 5; j++) {

				if (i <= j) {

					System.out.print("*");
				} else {
					System.out.print(ch);
					ch++;
				}
			}
			System.out.println();

		}

	}

}
