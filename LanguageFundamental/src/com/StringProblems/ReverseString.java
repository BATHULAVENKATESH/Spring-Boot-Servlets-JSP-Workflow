package com.StringProblems;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String");
		
		String str = "reverse";
		
		String str2="";

		
		for(int i = str.length() - 1 ; i>=0; i--) {
			
			str2 = str2 + str.charAt(i);
			
		}
		
		System.out.println("Reverse of a number   :" +str2);
	}

}
