package Searching;

public class IndexOfFirstOccurance {

	static public int occuranceOfNumber(int array[], int low, int high, int x) {
		
		
		if(low>high) {
		     return -1;
		}
		

		int mid = low + (high - low) / 2;

		if (x > array[mid]) {

		   return 	occuranceOfNumber(array, mid + 1, high, x);
		}

		else if (x < array[mid]) {

			return occuranceOfNumber(array, low, mid - 1, x);
		}

		else {

			if (mid == 0 || array[mid - 1] != array[mid]) {
				return mid;
			} else {

				return occuranceOfNumber(array, low,  mid - 1, x);
			}
		}
		
	}
		

	public static void main(String[] args) {

		int array[] = { 1, 1, 2, 3, 3, 4, 5, 5, 5 };

		int n = array.length;

		int low = 0, high = n - 1;

		int x = 1;

		int index = occuranceOfNumber(array, low, high, x);

		System.out.println(index);

	}

}
