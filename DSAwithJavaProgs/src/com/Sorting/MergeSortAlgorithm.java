package com.Sorting;

public class MergeSortAlgorithm {

	static void mergeSort(int arr[], int low, int high) {
		
		if(low>=high) {
			
			return ;
		}

		int mid = low + (high - low) / 2;

		mergeSort(arr, low, mid);

		mergeSort(arr, mid + 1, high);

		merge(arr, low, mid, high);

	}
	
	static void merge(int[] arr, int low, int mid, int high) {

		int n1 = mid - low + 1;

		int n2 = high - mid;

		int left[] = new int[n1];

		int right[] = new int[n2];

		for (int i = 0; i < n1; i++) {

			left[i] = arr[low + i];

		}
		for (int i = 0; i < n2; i++) {

			right[i] = arr[mid+1+i];
		}

		int i = 0, j = 0, k = low;

		while (i < n1 && j < n2) {

			if (left[i] <= right[j]) {

				arr[k] = left[i];

				i++;
				k++;
			}

			else {

				arr[k] = right[j];
				k++;
				j++;
			}
		}

			while (i < n1) {

				arr[k] = left[i];
				i++;
				k++;
			}

			while (j < n2) {
				arr[k] = right[j];

				k++;
				j++;

			}
		}
	

	public static void main(String[] args) {
		
		int arr[] = {6,2,5,5,8,0};
		
		int low = 0;
		
		int high =  arr.length-1;
		
		mergeSort( arr, low,  high);
		
		for(int i = 0;i<arr.length;i++) {
			
			System.out.print(arr[i]+ " ");
			
		}
	
		

	}

}
