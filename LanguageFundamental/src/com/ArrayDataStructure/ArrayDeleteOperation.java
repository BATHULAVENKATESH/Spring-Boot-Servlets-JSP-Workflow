package com.ArrayDataStructure;

public class ArrayDeleteOperation {

	static int deleteArray(int array[], int n, int x) {

		for (int i = 0; i < n; i++) {

			if (array[i] == x) 
				break;
			
			if (i == n)
				return n;
			for (int j = i; j < n - 1; j++) 

				array[j] = array[j + 1];
			

		}
		return (n - 1);
	}

	public static void main(String[] args) {

		int array[] = { 1, 2, 3, 4, 5 };

		int n = array.length;

		int x = 4;

		 n = deleteArray(array, n, 5);
		
		for(int i=0;i<n;i++) {
			System.out.print(array[i]+" ");
		}
		
	}

}
