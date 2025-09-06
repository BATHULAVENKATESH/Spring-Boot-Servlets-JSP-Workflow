package com.Arrays;

public class SumAndAvgofArray {

	public static void main(String[] args) {
		
		int[] num = {45,67,89,23,4,6,-7,-8,3,4,-8};
		
		int size = num.length;
		
		System.out.println(size);
		
		// sum and avg let take some values
		
		double sum = 0;
		
		double avg=0;
		
		
		for(int i =0; i<size; i++) {
			
			sum= sum + num[i];  // sum of array
			
		}
		
		avg = sum/size;
		
		
	
		
		
		
		System.out.println("the array sum value:" +sum);
		
		System.out.println("the avg of array:" +avg);
		
		
		
		
		

	}

}
