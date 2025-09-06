package com.ArrayDataStructure;

public class FindMissingNumber {

	public static void main(String[] args) {
		
		int array[] = {1,2,4,5,6};
		
		int sum=0;
		int n= array.length;
		
		for(int i=0;i<n;i++){
			
			   sum=sum+array[i];
			   
			   int previous =sum;
			   
			   if(sum>=previous) {
				 
				   System.out.println(array[i]);;
			   }

	}
	}
}


