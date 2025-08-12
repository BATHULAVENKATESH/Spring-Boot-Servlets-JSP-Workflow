 package com.Arrays;

public class isPrime {
	
	// time complexity is 0(n) 	naive approach

	
	static boolean issPrime(int n) {
		
		if(n==1)
		return false;
		
//		time complexity is 0(n) 	naive approach
		
//		for(int i=2;i<n;i++) {
//			
//			if(n%i==0) {
//				return false;
//			}
//		}
		
		// time complexity is 0(root n) 
		
//		for(int i=2;i*i<=n;i++) {
//			if(n%i==0) {
//				return false;
//			}
//		}
		
		
		// time complexity is 0(cube root n) best efficient way
		
		if(n==2||n==3) {
			return true;
		}
		
		if(n%2==0||n%3==0) {
			
			return false;
		}
		
		for(int i=5;i*i<=n;i=i+6) {
			
			if(n%i==0||n%(i+2)==0) {
				return false;
			}
		}
		
		return true;
		
		
	}

	public static void main(String[] args) {
		
	boolean c =	issPrime(6);
	
	System.out.println(c);
	

	}

}
