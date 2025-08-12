package com.Arrays;

public class ThreeDimensionalArray {

	public static void main(String[] args) {
		
		// three dimensional using int for loop
		
//		int array[][][] = new int[3][3][3];
//		
//		array[1][2][1] = 34;
//		
//		
//		for(int i=0;i<array.length;i++) {
//			for(int j=0;j<array[i].length;j++) {
//				
//				for(int k=0;k<array[i][j].length;k++) {
//					
//					System.out.print(array[i][j][k]+" ");
//				}
//				System.out.println();
//			}
//			
//			System.out.println();
//		}
		
		
		// using string for loop
		
		String[][][] src = new String[3][3][3];
		
		
		src[0][0][0] = "virat";
		
		src[2][2][2] = "venky";
		
		for(int i=0;i<src.length;i++) {
			
			for(int j=0;j<src[i].length;j++) {
				
				for(int k=0;k<src[i][j].length;k++) {
					
					System.out.println(src[i][j][k]+" ");
				}
				
				System.out.println();
				
				
			}
			
		}
		
		
		
	
				
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
