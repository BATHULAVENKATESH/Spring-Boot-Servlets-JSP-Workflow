package com.Arrays;

public class AnonymousArray {
	
	static public  void arraymethod(int[] a) {
		
		for(int i=0; i<a.length;i++) {
			
			System.out.println(a[i]);
			
			
		}
		
		
		

	}
	
	// Anonymous array means passing array values through method

	public static void main(String[] args) {
		
		arraymethod(new int[] {1,2,3,4,5,6,7,8});
		
	//	int[] a= {1,2,3,4,5,6,7,8};
		
		
		
	}

}
