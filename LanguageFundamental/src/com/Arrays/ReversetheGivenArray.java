package com.Arrays;

public class ReversetheGivenArray {

	public static void main(String[] args) {
		
		int array[]= {1,2,3,4,5,6};
		
		
		int n = array.length;
		
		System.out.println("array before reverse");
		
		for(int i = 0; i<n; i++) {
			
			System.out.print(array[i]+" ");
		}
		
		System.out.println("array after reverse");
		for(int i = n - 1  ; i>=0;i--) {
			
			System.out.print(array[i]+ " ");
		}

	}

}
