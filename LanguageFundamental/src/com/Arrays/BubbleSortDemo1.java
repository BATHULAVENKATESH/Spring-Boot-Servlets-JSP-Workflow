package com.Arrays;

public class BubbleSortDemo1 {

	public static void main(String[] args) {
		
		int[] array= {8,2,6,57,8,9};  // sort an array using bubble sort
		
		int temp =0;
		for(int i=0;i<array.length;i++) {
			
			for(int j=0; j<array.length-1;j++) {
				
				if(array[j]>array[j+1]) {
					
					
					temp = array[j];
					
					array[j] = array[j+1];
					
					array[j+1] = temp;
					
					
				}
			}
			
			
		}
		
		for(int i=0;i<array.length;i++) {
			
			System.out.print(array[i]+" ");
		}
		
		
		

	}

}
