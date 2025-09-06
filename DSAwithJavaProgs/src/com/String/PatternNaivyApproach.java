package com.String;

public class PatternNaivyApproach {

	static void returnPatternIndex(String str, String Pattern) {

		int n = str.length();
		int m = Pattern.length();

		for (int i = 0; i <= n - m; i++) {

			int j;
			for (j = 0; j < m; j++) {

				if (Pattern.charAt(j) != str.charAt(i+j))

					break;
			}

			if (j == m) {
				System.out.print(i+" ");
			}

		}

	}

	public static void main(String[] args) {

		String str = "ABABABCD";
		String Pattern = "ABAB";

		returnPatternIndex(str, Pattern);

	}

}
