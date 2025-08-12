package com.ArrayDataStructure;

public class SecondLargestReturnIndex {

	static int largestindex(int array[], int n) {

		int largest = 0;

		for (int i = 1; i < n; i++) {

			if (array[i] > array[largest]) {
				largest = i;

			}

		}
		return largest;

	}

	static int secondLargest(int array[], int n) {

		int largest = largestindex(array, n);

		int sndlargest = -1;

		for (int i = 1; i < n; i++) {

			if (array[i] != array[largest]) {

				if (sndlargest == -1) {

					sndlargest = i;

				} else if (array[i] != array[largest]) {

					sndlargest = i;
				}

			}

		}

		return sndlargest;
	}

	public static void main(String[] args) {

		int array[] = { 3, 2, 6, 8 };

		int n = array.length;

		int l = secondLargest(array, n);

		System.out.println(l);

	}

}
