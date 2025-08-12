package com.Arrays;

import java.util.Scanner;

public class ArrayPrimeNumberwithScannerclass {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Array Size");
		
		int size = sc.nextInt();
		
		int[] array = new int[size];
		
		System.out.println("Enter array values");
		
		for(int i=0;i<array.length;i++) {
			
			array[i] = sc.nextInt();
		}
		
		System.out.println("Prime Numbers");
		
		System.out.println(" ");
		
		 for(int i=0;i<array.length;i++) {
			 
			 boolean status = true;
			 
			 if(array[i]>0) {
				 
				 for(int j=2;j<array[i];j++) {
					 
					 if(array[i]%j==0) {
						 status = false;
						 
						 break;
					 }
					 
				 }
				 
				 if(status) {
					 
					 System.out.println(array[i]+" ");
				 }
				 
			 }
		 }

	}

}
