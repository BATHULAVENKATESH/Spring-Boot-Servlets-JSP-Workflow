package com.patterns;

public class Pattern12 {

	public static void main(String[] args) {
		/*
		 * * * * *
		 */

		int n = 4;

		for (int i = 0; i < n; i++) {
			
			for (int space = 0; space < n - i; space++) {

				System.out.print(" ");

			}
			
			System.out.println("*");
			
			for (int space = i; space > 0; space++) {

				System.out.print(" ");

			}
			
			System.out.println("*");
			

		}
		
		
		
		

	}

}
