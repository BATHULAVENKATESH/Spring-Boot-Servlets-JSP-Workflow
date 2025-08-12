package com.ArrayDataStructure;

public class MaximumLengthEvenOddSubArray {

	static int maxLength(int array[], int n) {

		int res = 1;

		for (int j = 0; j < n; j++) {

			int curr = 1;

			for (int i = 1; i < n; i++) {

				if ((array[i] % 2 != 0 && array[i + 1] % 2 == 0) || (array[i] % 2 == 0 && array[i + 1] != 0)) {

					curr++;

				} else {

					break;
				}
				res = Math.max(res, curr);
			}

		}
		return res;
	}

	public static void main(String[] args) {

		int[] array = { 2, 7, 8};

		int n = array.length;

		System.out.println(maxLength(array, n));

	}

}
