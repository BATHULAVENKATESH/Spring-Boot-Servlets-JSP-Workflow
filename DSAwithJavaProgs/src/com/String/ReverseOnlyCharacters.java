package com.String;

public class ReverseOnlyCharacters {

	public static void main(String[] args) {

		String s = "ab-cd";

		System.out.println(reverse(s));

	}

	public static String reverse(String s) {
		char ch[] = s.toCharArray();

		int start = 0;
		int end = s.length() - 1;

		while (start <= end) {

			if (!Character.isLetter(ch[start])) {

				start++;

			}

			else if (!Character.isLetter(ch[end])) {

				end--;

			}

			else {

				char temp = ch[start];

				ch[start] = ch[end];

				ch[end] = temp;
				start++;
				end--;

			}

		}
		return new String(ch);

	}

}
