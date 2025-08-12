package Searching;

public class IterativeIndexofFirstOccuranceBestSolu {

	static public int firstOccurance(int array[], int n, int x) {

		int low = 0, high = n - 1;

		while (low <= high) {

			int mid = low + (high - low) / 2;

			if (array[mid] > x) {

				high = mid - 1;
			}

			else if (array[mid] < x) {

				low = mid + 1;

			}

			else {

				if (mid == 0 || array[mid - 1] != array[mid]) {

					return mid;

				} else {

					high = mid - 1;
				}
			}

		}
		return -1;
	}

	public static void main(String[] args) {

		int array[] = { 1, 2, 3, 3, 4, 5, 6, 7 };

		int n = array.length;

		int x = 3;

		int index = firstOccurance(array, n, x);

		System.out.println(index);

	}

}
