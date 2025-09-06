package Searching;

public class SearchInInfiniteArrayEfficientSol {

	// efficient solution with time complexity is 0(log(position))

	static public int search(int array[], int x) {

		if (array[0] == x) {

			return 0;
		}

		int i = 1;

		while (array[i] < x)

			i = i * 2;

		if (array[i] == x)

			return i;

		return searchArray(array, x, i / 2 + 1, i - 1);

	}

	static public int searchArray(int array[], int x, int low, int high) {

		int mid = low + (high - low) / 2;

		if (array[mid] == x) {

			return mid;
		}

		else if (array[mid] > x) {

			high = mid - 1;
		}

		else {

			low = mid + 1;
		}

		return -1;

	}

	public static void main(String[] args) {

		int array[] = { 2, 3, 4, 5, 6, 7, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 99 };

		int x = 1;

		int index = search(array, x);

		System.out.println(index);

	}

}
