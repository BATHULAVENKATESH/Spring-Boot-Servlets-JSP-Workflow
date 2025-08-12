package com.ArrayDataStructure;

public class MaximumSubArray {

//	naivy approach  time complexity  is 0(n^2)

	/*
	 * static int maxSubValue(int[] array, int n) {
	 * 
	 * int res = array[0];
	 * 
	 * for (int i = 0; i < n; i++) {
	 * 
	 * int curr = 0;
	 * 
	 * for (int j = i; j < n; j++) {
	 * 
	 * curr = curr + array[j];
	 * 
	 * res = Math.max(res, curr); } }
	 * 
	 * return res; }
	 */

	// Efficient solution best way O(n) time complexity

	static int maxSub(int array[], int n) {

		int maxEnding = array[0];

		int res = array[0];
		
		for (int i = 1; i < n; i++) {

			maxEnding = Math.max(maxEnding + array[i], array[i]);

			res = Math.max(maxEnding, res);

		}

		return res;
	}

	public static void main(String[] args) {

		int array[] = { 0, 0, 1, 2, 17, -19 };

		int n = array.length;

		System.out.println(maxSub(array, n));

	}

}
