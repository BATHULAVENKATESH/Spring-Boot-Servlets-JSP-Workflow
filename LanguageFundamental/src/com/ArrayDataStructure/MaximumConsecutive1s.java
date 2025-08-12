package com.ArrayDataStructure;

public class MaximumConsecutive1s {

	static int maximumConsecutiveOnesinArray(int array[], int n) {

		int res = 0;

		int curr = 0;

		for (int i = 0; i < n; i++) {

			for (int j = 0; j < n; j++) {

				if (array[j] == 1) {

					curr++;

					res = Math.max(curr, res);

				} else {

					curr = 0;
				}

			}

		}

		return res;
	}

	public static void main(String[] args) {

		int[] array = { 0, 1, 1, 1, 0, 1, 0, 1, 1, 1, 0, 0, 1 };

		int n = array.length;

		int count = maximumConsecutiveOnesinArray(array, n);

		System.out.println("maximum consecutive ones is" + count);
	}

}
