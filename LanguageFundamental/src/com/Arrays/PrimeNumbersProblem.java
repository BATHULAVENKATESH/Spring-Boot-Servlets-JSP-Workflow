package com.Arrays;

import java.util.Scanner;

public class PrimeNumbersProblem {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("size of array");
		
		int s = sc.nextInt();
		
		int[] array = new int[s];
		
		System.out.print("enter array values");
		
		for(int i=0;i<array.length;i++) {
			
			array[i] = sc.nextInt();
			
			System.out.println(array[i]);	
		}
		
	}

}
