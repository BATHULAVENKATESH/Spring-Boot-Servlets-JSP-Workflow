package com.patterns;

public class PatternSix {

	public static void main(String[] args) {

		int i, j, k;
		char c = 65;

		for (i = 1; i <= 4; i++) {

			for (j = i; j < 4; j++) {

				System.out.print(" ");

			}
			for (k = 1; k <= i; k++) {

				System.out.print(c + " ");
			}
			c++;

			System.out.println();

		}

	}

}
