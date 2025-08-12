package com.ArrayDataStructure;

public class ReturnLargestElementindexArrayNaiveApproach {

	static int largest(int array[], int n) {

		for (int i = 0; i < n; i++) {
			boolean flag = true;

			for (int j = 0; j < n; j++) {

				if (array[j] > array[i]) {
					flag = false;

					break;

				}
				if (flag == true) {
					return i;
				}
			}

		}

		return -1;

	}

	public static void main(String[] args) {

		int array[] = { 1, 2, 3, 4, 5, 6, 7 };

		int n = array.length;

		int nn = largest(array, n);

		System.out.println("the value:" +nn);

	}

}
