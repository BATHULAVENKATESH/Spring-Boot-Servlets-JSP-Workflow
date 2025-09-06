package com.ArrayDataStructure;

public class PrintFrequencyOfElements {

	static void frequency(int array[], int n) {

		int freq = 1, i = 1;

		while (i < n && array[i - 1] == array[i]) {

			freq++;
			i++;

		}

		System.out.println(array[i - 1] + " " + freq);

		i++;

		freq = 1;


		if (n == 1 || array[n - 1] != array[n - 2]) {

			System.out.println(array[n - 1] + " " + 1);
		}
	}
	

	public static void main(String[] args) {

		int array[] = { 1, 2, 2, 3, 4, 4 };

		int n = array.length;

		frequency(array, n);

	}
}
