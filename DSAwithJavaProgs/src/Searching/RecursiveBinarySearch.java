package Searching;

public class RecursiveBinarySearch {

	static public int rBinary(int array[], int low, int high, int x) {

		if (low > high)

			return -1;

		int mid =( low + high) / 2;
		
		if(array[mid]==x) {
			
			return mid;
		}

		else if (array[mid] > x) {

			return rBinary(array, low, mid - 1, x);
		} else {

			return rBinary(array, mid + 1, high, x);
		}

	}

	public static void main(String[] args) {

		int array[] = { 1, 4, 7, 8 };

		int n = array.length;

		int low = 0, high = n - 1;

		int x = 7;

		 int index= rBinary(array, low, high, x);
		  
		  System.out.println(index);

	}

}
