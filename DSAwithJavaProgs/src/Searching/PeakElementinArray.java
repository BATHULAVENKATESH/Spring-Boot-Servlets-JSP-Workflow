package Searching;

public class PeakElementinArray {

	static public int searchPeak(int array[]) {
		
		// efficient solution 0(log(n)) time complexity
		
		// this way is not that better for peak with binary search

		int low = 0, high = array.length - 1;

		while (low <= high) {

			int mid = low + (high - low) / 2;

			if ((mid == 0 || array[mid - 1] <= array[mid]) && (mid == array.length - 1)
					|| (array[mid + 1] <= array[mid])) {

				return mid;

			}

			if ((mid > 0) || array[mid - 1] >= array[mid]) {

				high = mid - 1;
			} else {

				low = mid + 1;
			}

		}
		return -1;

	}
	
	static  public int search(int array[]){
		
		int low = 0, high = array.length-1;
		
		int mid = low+high-low/2;
		
		if(mid==0) {
			return mid;
		}
		if(mid==array.length-1) {
			
			return mid;
		}
		
		for(int i=0;i<array.length;i++) {
			
			if(array[i]>array[i-1]&&array[i+1]>array[i]){
				
				return i;
				
				
			}
		}
		
		return -1;
		
	}
	
	
	

	public static void main(String[] args) {

		int array[] = { 1, 4, 3, 5, 6, 5, 7, 6, 8 };
		
		int peak1 = search(array);
		
		System.out.println(peak1);

		int peak = searchPeak(array);
		
		System.out.println(peak);

	}

}
