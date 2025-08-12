package com.patterns;

public class PatternNine {

	public static void main(String[] args) {

		int i, j;

		//char ch = 'A';

		for (i = 1; i <= 3; i++) {

			char ch = 'A';

			for (j = 1; j <= 3; j++) {

				if (i >= j) {

					System.out.print(ch);
					
					ch++;

				} else {

					System.out.print(" ");

				}
				// System.out.println();
			}
			System.out.println();
		}

	}

}
