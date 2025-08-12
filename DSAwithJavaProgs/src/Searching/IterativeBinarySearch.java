package Searching;

public class IterativeBinarySearch {

	static int binarySearch(int array[], int n, int x) {

		int low = 0, high = n - 1;

		while (low <= high) {

			int mid = low + (high-low)/ 2;

			if (array[mid] == x) {

				return mid;

			} else if (array[mid] > x) {

				low = mid + 1;

			} else {

				high = mid - 1;

			}

		}

		return -1;

	}

	public static void main(String[] args) {

		int array[] = { 34, 5, 6, 7, 8 };

		int x = 4;

		int n = array.length;

		// int x = 5;

		int number = binarySearch(array, n, x);

		System.out.println(number);

	}

}
