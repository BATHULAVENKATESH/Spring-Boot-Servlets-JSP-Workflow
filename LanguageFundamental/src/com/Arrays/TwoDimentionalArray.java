package com.Arrays;

public class TwoDimentionalArray {

	public static void main(String[] args) {

//		int array[][] = new int[3][3]; // array creation declaration
//
//		// 0 ,1,2 // 0,1,2
//
//		// initialization
//
//		01 02 03
//		
//		10 11 12
//		
//		20 22 23
//
//		array[0][0] = 34;
//
//		array[1][1] = 56;
//
//		array[2][2] = 65;
//
//		for (int i = 0; i < array.length; i++) {
//
//			for (int j = 0; j < array[i].length; j++) {
//
//				System.out.print(array[i][j] + " ");
//			}
//
//			System.out.println(" ");
//		}

		int array1[][][] = new int[3][3][3];

		array1[0][0][0] = 34;
		
		array1[1][1][1] = 34;
		
		array1[2][2][2] = 34;
		

		for (int i = 0; i < array1.length; i++) {

			for (int j = 0; j < array1[i].length; j++) {
				for (int k = 0; k < array1[j].length; k++) {
					System.out.print(array1[i][j][k] + " ");
				}
				
				System.out.println();
			}
		}

	}

}
