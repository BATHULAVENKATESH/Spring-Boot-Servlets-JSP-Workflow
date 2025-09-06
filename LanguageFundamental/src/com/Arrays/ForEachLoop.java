package com.Arrays;

public class ForEachLoop {
	
	public static void main(String[] args) {
		
		int array[] = {1,2,3,4,5,6,7,8};
		
		int n = array.length;
		
     	int sum = 0;
//		
//		for(int i =0; i<n;i++) {
//			
//			sum = sum+ array[i];
//		
//		
//    	}
//		
//		System.out.println(sum);
		
    	for(int arr : array) {
		
			sum = sum + arr;
		}
	  System.out.println(sum);
		
		
		
	}
}
		