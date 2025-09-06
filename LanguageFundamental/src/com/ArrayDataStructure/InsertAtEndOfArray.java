package com.ArrayDataStructure;
//
//public class InsertAtEndOfArray {
//	
//  static	int insert(int[] arr, int n, int x, int cap, int pos) {
//	  
//	  
//	  if(n>=cap) {
//		  
//		  System.out.println("insertion cannot possible array is full");
//		  return n ;
//	  }
//	  
//	  int idx = pos -1;
//	  
//	  for(int i = n-1; i>=idx;i++) {
//		  
//		  arr[i+1] = arr[i];
//	  }
//	  
//	   arr[idx] = x;
//	   
//	   return n+1;
//  }
//	
//	public static void main(String[] args) {
//		
//		int[] arr= new int[10];
//		
//		arr[0] = 7;
//		arr[1] = 8;
//		arr[2] = 9;
//		arr[3] = 10;
//		arr[4] = 11;
//		
//		int pos = 3;
//		
//		int x = 99;
//		
//		int cap = 10;
//		
//		int n = 5;
//		
//		n=insert(arr,5,56,10,1);
//		
//		for(int i = 0 ; i< n ;i++) {
//			
//			System.out.println(arr[i]+ " ");
//			
//		}
//		
//	}
//
//}








public class InsertAtEndOfArray {

    // Function to insert an element into the array
    public static int insert(int arr[], int n, int x, int cap, int pos) {
        // Check if the array has enough capacity to add a new element
        if (n >= cap) {
            System.out.println("Cannot insert element. Array is full.");
            return n; // Return the original size if insertion is not possible
        }

        // Calculate the index for insertion (pos is 1-based, convert to 0-based)
        int index = pos - 1;

        // Shift elements to the right to create space for the new element
        for (int i = n - 1; i >= index; i--) {
            arr[i + 1] = arr[i];
        }

        // Insert the new element at the specified position
        arr[index] = x;

        // Return the new size of the array
        return n + 1;
    }

    public static void main(String[] args) {
        // Example array with some initial elements
        int arr[] = new int[10];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        arr[4] = 5;

        // Initial size of the array
        int n = 5;

        // Element to be inserted
        int x = 99;

        // Capacity of the array
        int cap = 10;

        // Position to insert the new element (1-based index)
        int pos = 3;

        // Insert the element
        n = insert(arr, n, x, cap, pos);

        // Print the array after insertion
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
