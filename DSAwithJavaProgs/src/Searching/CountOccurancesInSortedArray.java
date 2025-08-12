package Searching;

public class CountOccurancesInSortedArray {

	static public int countOccurances(int array[], int x, int n) {

		int first = firstOccurance(array, n, x);

		if (first == -1) {

			return 0;
		}

		else {

			return (IterativeOccuranceOfIndex(array, x, n) - first + 1);

		}

	}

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

	static public int IterativeOccuranceOfIndex(int array[], int x, int n) {

		int low = 0, high = n - 1;

		while (low <= high) {

			int mid = low + (high - low);

			if (array[mid] > x) {

				high = mid - 1;
			}

			else if (array[mid] < x) {
				low = mid + 1;
			} else {

				if (mid == n - 1 || array[mid] != array[mid + 1]) {

					return mid;
				} else {

					low = mid + 1;
				}
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		int array[] = { 1, 2, 3, 3, 4, 5, 6, 7 };

		int n = array.length;

		int x = 7;

		firstOccurance(array, n, x);

		IterativeOccuranceOfIndex(array, x, n);
		
		int count = countOccurances(array, x, n);
		System.out.println(count);

	}

}
