package com.ArrayDataStructure;

public class LeftRotateByDplaces {
	
	//First Method by using leftrotatebyOneplace method

/*	static void leftRotateByone(int array[], int n, int d) {

		int temp = array[0];

		for (int i = 1; i < n; i++) {

			array[i - 1] = array[i];

		}
		array[n - 1] = temp;

	}

	static void leftRotateByD(int array[], int n, int d) {

		for (int i = 0; i < d; i++) {

			leftRotateByone(array, n, d);

		}
	} */
	
	/* -----------------------------------------------------------------------------------------------------------------*/

	
	// Method2 time complexity 0(n+d), 0(n) times , 0(d) auxiliary space
	
	
/*	static void leftRotateByD(int[] array,int n,int d) {
		
		int temp[] = new int[d];
		
		for(int i=0;i<d;i++) {
			
			temp[i] = array[i];
		}
		for(int i=d;i<n;i++) {
			
			array[i-d] = array[i];
		}
		for(int i=0;i<d;i++) {
			
			array[n-d+i] = temp[i];
		}
		
		
	}*/
	
	
	/*..................................................................................................................*/
	
	// Reverse method efficient way 
	
static	void leftRotateByD(int array[],int n, int d) {
		
		reverse(array,0,d-1);
		
		reverse(array,d,n-1);
		
		reverse(array,0,n-1);

	}
	
static   void	reverse(int array[], int low,int high){
		
		while(low<high) {
			
			int temp = array[low];
			
			array[low] = array[high];
			
			array[high] = temp;	
			
			
			low++;
			
			high--;
			
		}
	}
	
	   public static void main(String[] args) {

		int[] array = { 1, 2, 3, 4, 5 };

		int d = 5;

		int n = array.length;

		leftRotateByD(array, n, d);

		for (int arr : array) {

			System.out.print(arr);
		}

	}

}
