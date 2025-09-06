package Searching;

public class SearchinInfiniteArray {

	static public int search(int array[], int x) {
		
		// time complexity is 0(position)
		
		// space complexity is 0(1)

		int i = 0;

		while (true) {

			if (array[i] == x) 
				return i;
			if (array[i] > x) 

				return -1;

			i++;
		}

	}

	public static void main(String[] args) {

	//	int array[] = {3,3, 4, 5, 6,,,,,,,,,,,,,,,,,,,, infinite array };

		int x = 9;

	//	int index = search(array, x);
		
	//	System.out.println(index);

	}

}
