package com.DynamicProgramming;

public class LargestCommonSubSequence {

	public static void main(String[] args) {

		String s1 = "ABCDGH";

		String s2 = "AEDFHR";

		int count = 0;
		for (int i = 0; i < s1.length(); i++) {

			for (int j = 0; j < s2.length(); j++) {

				if (s1.charAt(i) == s2.charAt(j)) {

					count++;

					i++;
					j++;
				}
			}
		}

		System.out.println(count);

	}

}
