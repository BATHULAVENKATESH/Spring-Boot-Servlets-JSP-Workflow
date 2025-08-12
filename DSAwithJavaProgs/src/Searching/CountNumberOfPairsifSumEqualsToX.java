package Searching;

public class CountNumberOfPairsifSumEqualsToX {

	// Naivy Approach

	static boolean countNumberOfPairs(int array[], int x) {

		int n = array.length;

		for (int i = 0; i < n; i++) {

			for (int j = i + 1; j < n; j++) {

				for (int k = j + 1; k < n; k++) {

					if (array[i] + array[j] + array[k] == x) {

						return true;
					}

				}
			}
		}

		return false;

	}

	// Two Pointer Approach time complexity is O(n)

	static int CountSumofTwoNumbersisX(int array[], int x) {

		int n = array.length;

		int left = 0, right = n - 1;

		int count = 0;

		while (left < right) {

			if (array[left] + array[right] == x) {

				count++;
				left++;
				right++;
			}

			else if (array[left] + array[right] < x) {

				left++;
			}

			else {
				right--;

			}

		}

		return count;
	}

	public static void main(String[] args) {

		int array[] = { 3, 6, 9, 12, 15, 18 };
		int x = 18;

		int countis = CountSumofTwoNumbersisX(array, x);
		System.out.println(countis);
		
		
		System.out.println(countNumberOfPairs(array, x));

	}

}
