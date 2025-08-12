package com.Arrays;

import java.util.Scanner;

public class ScannerClassUsage {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in); // java.lang.Object --> java.util.Scanner
		// Scanner(InputStream source)
		// Constructs a new Scanner that produces values scanned from the specified
		// input stream.
		System.out.println("can you please enter the size:");
		int size = sc.nextInt();
		
		System.out.println("please enter the values for given size:"+size);
		int[] array = new int[size];

		for (int i = 0; i < size; i++) {
			
			array[i]=sc.nextInt();
		}
			
			System.out.println("representing the elements:");
			for(int i=0;i<size;i++) {
				
				if(array[i]%2==0) {
					System.out.print(array[i]+" ");
					
				}

		}
		
		
	}

}
