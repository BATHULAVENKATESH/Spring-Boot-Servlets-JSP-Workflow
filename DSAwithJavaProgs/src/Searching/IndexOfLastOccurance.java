package Searching;

import java.util.Scanner;

public class IndexOfLastOccurance {

	// time and space complexity is 0(log n)

	static public int lastOccurance(int array[], int low, int high, int x, int n) {

		if (low <= high) {

			int mid = low + (high - low) / 2;

			if (array[mid] < x) {

				return lastOccurance(array, mid + 1, high, x, n);
				
			} else if (array[mid] > x) {

				return lastOccurance(array, low, mid - 1, x, n);
				
			} else {

				if (mid == n - 1 || array[mid] != array[mid + 1]) {

					return mid;
					
				} else {

					return lastOccurance(array, mid + 1, high, x, n);
				}
			}
		}
		return -1;

	}
	
	
	// Iterative Solution 
	
	// time complexity is 0(1), space is 0(log n)
	
	static public int IterativeOccuranceOfIndex(int array[], int x, int n ) {
		
		int low = 0, high = n-1;
		
		while(low<=high) {
			
			int mid = low+(high-low);
			
			if(array[mid]>x) {
				
				high = mid-1;
			}
			
			else if(array[mid]<x) {
				low = mid+1;
			}
			else {
				
				if(mid!=n-1|| array[mid]!=array[mid+1]) {
					
					return mid;
				}
				else {
					
					low = mid+1;
				}
			}
		}
		return -1;
	}

	public static void main(String[] args) {

		int array[] = { 2, 2, 3, 3, 4, 5, 5, 6, 6, 6 };

		int n = array.length;

		int low = 0, high = n - 1;

		Scanner sc = new Scanner(System.in);

		System.out.println("enter value x:");

		int x = sc.nextInt();

		int index = lastOccurance(array, low, high, x, n);
		
		int iterativeIndex =  IterativeOccuranceOfIndex(array,x,n);
		
		System.out.println(index);
		
		System.out.println(iterativeIndex);

	}

}
