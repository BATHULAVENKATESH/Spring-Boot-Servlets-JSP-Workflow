package Searching;

public class Count1sInaSortedBinaryArray {

	static public int Count1s(int array[], int n) {

		int low = 0, high = n - 1;

		if (low > high) {
			return -1;

		}

		while (low <= high) {

			int mid = low + (high-low) / 2;

			if (array[mid] == 0) {

				low = mid + 1;

			}

			else {

				if (mid == 0 || array[mid - 1] == 0) {

					return (n - mid);

				} else {

					high = mid - 1;
				}
			}
		}

		return 0;

	}

	public static void main(String[] args) {

		int array[] = { 0, 0, 0, 0,0,1,1,1};

		int n = array.length;

		int count = Count1s(array, n);

		System.out.println(count);

	}

}
