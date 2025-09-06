package com.Arrays;

public class JaggedArrayofArray {

	public static void main(String[] args) {
		
		int[][] array = new int[2][];
		
		array[0] = new int[3];
		
		array[1] = new int[3];
		
		
		array[0][0]=200;
		array[0][1]=200;
		array[0][2]=200;
		
		array[1][0]=200;
		array[1][1]=200;
		array[1][2]=200;
		
		for(int i=0;i<array.length;i++) {
			
			for(int j=0;j<array[i].length;j++) {
				
			 System.out.print(array[i][j]+" ");
		
				
			} 
			
			System.out.println();
			
		}

	}

}
