package com.ArrayDataStructure;

public class MoveZerousToEnd {

	static void moveZeroes(int array[]) {

		int n = array.length;

		/*
		 * for(int i=0;i<=n-1;i++) {
		 * 
		 * if(array[i]==0) {
		 * 
		 * for(int j=i+1;j<=n-1;j++) {
		 * 
		 * if(array[j]!=0) {
		 * 
		 * int temp = array[i];
		 * array[i] = array[j]; 
		 * 
		 * array[j] = temp; }
		 * 
		 * } } }
		 */

		// efficient way using count

		int count = 0;

		for (int i = 0; i < n; i++) {

			if (array[i] != 0) {

				int temp = array[i];

				array[i] = array[count];

				 array[count] = temp;

				count++;

			}
		}

	}

	public static void main(String[] args) {

		int array[] = { 8, 8, 0, 0, 4, 0 };

		moveZeroes(array);

		for (int arr : array)
			System.out.print(arr + " ");

	}

}
