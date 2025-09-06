package com.Arrays;

public class BubblewithFlagbestcomplexity {

	public static void main(String[] args) {

		int array[] = { 6, 3, 7, 9, 1 };

		int temp = 0;

		int flag = 0;

		for (int i = 0; i < array.length; i++) {

			// int flag=0;

			for (int j = 0; j < array.length - 1; j++) {

				if (array[j] > array[j + 1]) {

					temp = array[j];

					array[j] = array[j + 1];

					array[j + 1] = temp;

					flag = 1;

				}

				if (flag == 0) {

					break;
				}

			}
		}

		for (int i = 0; i < array.length; i++) {
			
			System.out.print(array[i] + " ");

		}
	}

}
