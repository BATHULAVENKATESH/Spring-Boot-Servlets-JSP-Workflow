package com.patterns;

public class PatternSeven {

	public static void main(String[] args) {

		int i, j;
		char ch = 'A';

		for (i = 1; i <= 5; i++) {

			for (j = 1; j <= 5; j++) {

				if (i >= j) {

					System.out.print(j);
				}

				else {

					System.out.print(ch);
				}

			}
			System.out.println();
			ch++;

		}

	}

}
