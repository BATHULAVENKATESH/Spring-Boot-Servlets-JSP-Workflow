package com.Arrays;

import java.util.ArrayList;

public class ProductOfArrayElements {

	public static void main(String[] args) {

		int array[] = { 1, 2, 3, 4 };

		ArrayList<Integer> list = new ArrayList<Integer>();

		for (int i = 0; i < array.length; i++) {

			int count = 1;

			for (int j = 0; j < array.length; j++) {

				if (i != j) {

					count = array[j] * count;

				}

			}

			list.add(count);

		}

		for (int i = 0; i < list.size(); i++) {

			System.out.print(list.get(i) + " ");
		}

	}

}
