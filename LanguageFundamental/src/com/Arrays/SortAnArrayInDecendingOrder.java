package com.Arrays;

public class SortAnArrayInDecendingOrder {

	public static void main(String[] args) {
		
		int array[] = {1,2,3,6889,9876,9};
		int temp=0;
		
		for(int i=array.length-1;i>=0;i--) {
			for(int j=array.length-1;j>=1;j--) {
				
				if(array[j-1]>array[j]) {
					
					temp = array[j-1];
					array[j-1] = array[j];
					array[j] = temp;
					
					
				}
				
				
			}
		}
		for(int i = array.length-1 ; i>=0;i--) {
			
			System.out.print(array[i]+" ");
		}
 
	}

}
