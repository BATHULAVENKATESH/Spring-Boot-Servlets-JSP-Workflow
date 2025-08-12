package com.ArrayDataStructure;

public class MajorityElementWithMooreAlgo {

	// Naivy Approach O(n^2) time complexity
	/*
	 * static int returnIndexOfMajorityElement(int array[], int n) {
	 * 
	 * for (int i = 0; i < n; i++) {
	 * 
	 * int count = 1;
	 * 
	 * for (int j = 1; j < n; j++) {
	 * 
	 * if (array[j] == array[i]) {
	 * 
	 * count++; }
	 * 
	 * if (count > n / 2) {
	 * 
	 * return i;
	 * 
	 * }
	 * 
	 * }
	 * 
	 * } return -1;
	 * 
	 * }
	 */

	
	// Boyer Moore Voting Algorithm timje Complexity(O(n))
	static int usingMooreVotingAlgoToFindMaximum(int array[], int n) {

		int count = 1, res = 0;

		for (int i = 1; i < n; i++) {

			if (array[res] == array[i])
				count++;

			else
				count--;

			if (count == 0) {

				res = i;

				count = 1;

			}

		}

		count = 0;

		for (int i = 0; i < n; i++) {

			if (array[res] == array[i]) {

				count++;
			}

			if (count > n / 2) {

				return res;

			}

		}

		return -1;

	}

	public static void main(String[] args) {

		int array[] = { 5,9,9,9,9,7,7,7,7,7,7,8};

		int n = array.length;

		// int result = returnIndexOfMajorityElement(array, n);

		int result = usingMooreVotingAlgoToFindMaximum(array, n);

		System.out.println(result);

	}

}
