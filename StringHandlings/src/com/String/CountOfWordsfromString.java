package com.String;

import java.util.Scanner;

public class CountOfWordsfromString {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter string");

		String sentences = sc.nextLine();

		String[] words = sentences.split("ven");// it will remove 'ven' from the input  and give output

		
	/*	int count = 0;
		
		for (String word : words) {

			System.out.print(word);
			
			count++;
		}
		
		
		System.out.println(count); */
		
	  
		
		String[] values = sentences.split(" "); // it wil remove spaces between the words 
		
		int count =0;
		  
		for (String value : values) {
			
			System.out.print(value);
			count++;
		}
		
		System.out.println(count);

	}

}
