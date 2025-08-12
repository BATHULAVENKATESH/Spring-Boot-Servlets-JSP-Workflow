package com.ArrayDataStructure;

public class RemoveDuplecatesFromSortedArrayandreturnNewArraywithnewSize {

	static int removeDuplecatesandReturn(int[] array, int n) {

//		int newsize = 1;
//
//		int temp[] = new int[n];
//
//		temp[0] = array[0];
//
//		for (int i = 1; i < array.length; i++) {
//
//			if (temp[newsize - 1] != array[i]) {
//
//				temp[newsize] = array[i];
//
//				newsize++;
//
//			}
//		}
//		
//		for(int i=0;i<newsize;i++) {
//			array[i] = temp[newsize];
//		}
//		 return newsize;
		
		int newSize = 1;
		
		for(int i = 0; i<array.length;i++) {
			
			if(array[i]!=array[newSize-1]) {
				
				array[newSize] = array[i];
				
				newSize++;
				
				
			}
		}	
		
		
		return newSize;
//		
	}

	public static void main(String[] args) {

		int[] array = { 5, 5, 6, 6, 6,7,8,9 };

		int n = array.length;

	//	removeDuplecatesandReturn(array, n);

		System.out.println(removeDuplecatesandReturn(array, n));
	}

}
