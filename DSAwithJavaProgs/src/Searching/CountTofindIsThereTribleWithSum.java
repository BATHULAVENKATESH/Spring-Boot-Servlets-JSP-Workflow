package Searching;

public class CountTofindIsThereTribleWithSum {

	static boolean CountSumofTrible(int array[], int n, int x) {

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
	

/*	static boolean SumisTrible(int array[], int x, int n){
		  
	  for(int i=0;i<n;i++) {
		
		countSumofTribleValue(array,i+1, n-1; x-array[i] );
		
		return true;
		
	}
 }
 */

	public static void main(String[] args) {

		int array[] = { 3, 8, 9, 15, 16, 19, 34 };

		int n = array.length;
		
		int x = 31;

		boolean value = CountSumofTrible(array, n, x);
		
		System.out.println(value);
		

	}

}
