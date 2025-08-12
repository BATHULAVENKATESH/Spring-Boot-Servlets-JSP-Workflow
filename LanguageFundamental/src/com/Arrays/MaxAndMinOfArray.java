package com.Arrays;

public class MaxAndMinOfArray {

	public static void main(String[] args) {
		
		int[] array = {23,4,5,6,7,8,94,5,7,87,895,76,67};
		
		 int size = array.length;
		 
		 int max= array[0];
		 
		 int mini = array[0];
		  
		 
		 for(int i=0;i<size;i++) {
			 
			if(  array[i] < mini ) {
			  
			  mini = array[i];
			}
			
			if (array[i] > max ) {
				
				max = array[i];
			}
		 }
		 
		 System.out.println(max);
		 System.out.println(mini);

	}

}
