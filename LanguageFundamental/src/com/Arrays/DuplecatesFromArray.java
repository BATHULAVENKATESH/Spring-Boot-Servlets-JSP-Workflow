package com.Arrays;

public class DuplecatesFromArray {

	public static void main(String[] args) {
		
		        int[] array = {1, 2, 3, 4, 5, 2, 6, 1, 7, 3};

		        System.out.println("Duplicate elements in the array:");
		        
		        for (int i = 0; i < array.length; i++) {
		        	
		            for (int j = i + 1; j < array.length; j++) {
		            	
		                if (array[i] == array[j]) {
		                	
		                    System.out.print(array[i]+" ");
		                    
		                    break; // To avoid printing the same element multiple times
	                    
		                }
		            }
		       
		       }

	}
}
		    
		