package com.ArrayDataStructure;

import java.util.ArrayList;

public class SearchandReturnIndexOfArray {

	static int search(int list[], int x) {

		for (int i = 0; i < list.length; i++) {

			if (list[i] == x) {

				return i;
			}

		}

		return -1;
	}

	public static void main(String[] args) {
		// it is linear search this type of search is for unsorted array it will take -
		// Big n time Complexity note: for sorted array we will do it with Binary Search It will take Log n time.

		int x = 5;
		int[] arr = new int[5];

		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		arr[3] = 4;
//		
//		ArrayList<Integer> list = new ArrayList<Integer>();
//		
//		list.add(12);
//		list.add(13);
//		list.add(34);

		int index = search(arr, 4);

		System.out.println("index  of array is:" + index);

	}

}
