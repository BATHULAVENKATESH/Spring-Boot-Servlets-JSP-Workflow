package com.ifelsewhile;

import java.util.Scanner;

public class BigOfThreeNumbers {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter a number");
		
		int a = sc.nextInt();
		
		System.out.println("enter b number");
		
		int b = sc.nextInt();
		
		System.out.println("entec number");
		
		int c = sc.nextInt();
		
		if(a>b && a>c) {
			
			System.out.println(a+"is big number");
		}
		else if(b>c) {
			
			System.out.println(b+"is big number");
		}
		
		else {
			
			System.out.println(c+"is big number");
		}	
		

	}

}
