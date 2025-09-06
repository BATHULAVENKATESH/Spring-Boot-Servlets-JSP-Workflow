package com.Arrays;



public class ArraysDemo1 {

	public static void main(String[] args) {

		int[] array; // array declaration

		array = new int[5]; // creation

		// Initialization of array

		array[0] = 22;
		array[1] = 23;
		array[2] = 24;
		array[3] = 25;
		array[4] = 26;

		// Representation
		System.out.println(array); // if you print object reference variable for array you will get address of
									// reference
									// variable i.e - [I@24d46ca6

		ArraysDemo1 v = new ArraysDemo1();

		System.out.println(v); // if you print object reference variable you will get address of reference
								// variable i.e com.Arrays.ArraysDemo1    @4517d9a3

		// Representation of collection of values

		// for loop is the best one wherever they ask about representation of values or
		// collection of values

		for (int i = 0; i < 5; i++) {

			System.out.print(array[i]);

			System.out.print(" ");

		}

		// String[] arr;

		// arr = new String[7];

		// second way of array declaration and creation

		String[] arr = new String[3];

		// Initialization of array

		arr[0] = "venky";
		arr[1] = "gfg";
		arr[2] = "fsf";
		
		for(int i=0; i<3; i++) {
			System.out.print(arr[i]);
			System.out.print(" ");

			
		}
		
		// declaration creation initialization at one place
		
		int arrayupdate[] = {1,2,3,4,5};
		
		// System.out.println(arrayupdate[4]);
		
		// representation of array
		
		for(int i=0; i<arrayupdate.length; i++) {
			
			System.out.println(" ");
			
		System.out.print(arrayupdate[i]);
		}
		

	}

}
