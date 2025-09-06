package com.patterns;

public class Patterntest {

	public static void main(String[] args) {
		
		 for(int i=1 ; i<=5; i++) {
			
		    System.out.print(i+" ");
		    
		     int n = 4; 
		     int sum = i;
			for(int j = 1; j<=i; j++) {
				
				
				if(j>=2) {
					sum = sum +n;
					 System.out.print(sum+" ");
					n--;
				}
			
				
			}
			
		    System.out.println();
		}
		
	}
}

	


