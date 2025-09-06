package com.StringProblems;

import java.util.Scanner;

public class CountVowelsandConsonants {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String");

		String str = "aeiou";

		String str2 = sc.nextLine().toLowerCase();


		int Vowelcount = 0;
		int consonantCount = 0;

		for (int i = 0; i < str2.length(); i++) { // VENKATESH
			
			char c = str2.charAt(i);

			if (c>= 'a' && c<='z') {
				
				if(c == 'a' || c== 'e' || c=='i' || c=='o' || c=='u') {
					
					Vowelcount++;
			}

				else {

					consonantCount++;
				}

			}
		}

		System.out.println("VOMELS" + Vowelcount);

		System.out.println("CONSONANT" + consonantCount);

	}

}
