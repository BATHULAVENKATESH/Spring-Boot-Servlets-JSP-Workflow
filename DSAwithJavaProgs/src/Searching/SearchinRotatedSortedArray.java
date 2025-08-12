package Searching;

public class SearchinRotatedSortedArray {

	public static void main(String[] args) {

		int array[] = { 4, 5, 6, 7, 2, 3 };

		int x = 7;

		
		// System.out.println(sortedRotated(array, x));
		
		System.out.println(sortedsearch(array,x));

	}
	
	// binary approach
	
	static public int sortedsearch(int array[], int x){
		
		int low = 0, high = array.length-1;
		
		while(low<=high) {
			
			int mid = low +(high-low)/2;
			
			if(array[mid]==x) {
				
				return mid;
			}
			
			if(array[low]<array[mid]) {
				
				if(x>=array[low]&&x<array[mid]) {
					
					high = mid-1;
				}
				
				else {
					
					low = mid+1;
				}
			}
			
			else {
				
				if(x>array[mid]&&x<=array[high]) {
					
					low = mid+1;
				}
				else {
					
					high = mid-1;
				}
			}
			
			
		}
	
		
		return -1;
	}
	
	
	
	// naivy approach 

	/*static public int sortedRotated(int array[], int x) {

		for (int i = 1; i <= array.length; i++) {

			if (array[i] == x) {
				return i;
			}

		}

		return -1;

	}*/
	
	
	

}
