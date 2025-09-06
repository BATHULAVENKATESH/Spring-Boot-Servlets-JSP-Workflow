package com.Sorting;

public class MergeTwoSortedArrays {
	
	// time complexity is theta(n+m)
	
	
	static void merge(int[] a, int[] b, int m , int n) {
		
		
		int i =0, j=0;
		
		if(a[i]<=b[j]) {
			System.out.print(a[i]+" ");
             i++;			
		}
		else {
			
			System.out.print(b[j]+" ");
			j++;
		}
		
		while(i<m) {
			
			System.out.print(a[i]+" ");
			i++;
		}
		while(j<n) {
			System.out.print(b[j]+" ");
			j++;
		}
			
	}

	public static void main(String[] args) {
		
		int a[] = {3,4,5};
		
		int b[] = {2,8};
		
		int m = a.length;
		
		int n = b.length;
		
		 merge(a,b,m,n);

	}

}
