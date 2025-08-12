package com.ifelsewhile;

import java.util.Scanner;

public class FactorialOfGivenNumber {
	
	//iterative method

/*	static int factorial(int n) {

		if (n == 0 || n == 1) {

			return 1;

		} else {

			int sum = 1;

			for (int i = 2; i <= n; i++) {

				sum = sum * i;

			}
			return sum;

		}

	}
	*/
	
	// recursive method
	static int reversemethod(int n) {
		
		if(n==0||n==1) {
			
			return 1;
		}
		
		return n * (n-1);
	}
	
	

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter a number:");

		int n = sc.nextInt();

	//	int factorialsum = reversemethod(n);
		
		int factsum = reversemethod(n);

		System.out.println(factsum);

	}

}
