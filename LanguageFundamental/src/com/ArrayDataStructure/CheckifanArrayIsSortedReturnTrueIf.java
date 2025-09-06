package com.ArrayDataStructure;

public class CheckifanArrayIsSortedReturnTrueIf {
	
	
	static boolean checkAndReturnIfArrayIsSorted(int[] array){
	
		// time complexity is O(n)
		
//		for( int i=0; i<array.length; i++) {
//			
//			if(array[i]>array[i+1]) {
//			   return false;
//			}
//		}
//		return true;
//	}
	
		
		// time complexity is 0(n Square)	
//	for(int i =0;i<array.length;i++) {
//		
//		for(int j=1;j<array.length;j++) {
//			
//			if(array[i]>array[j]) {
//				return false;
//			}
//			
//			
//		}
//	}
//	
//	return true;
//	}
		
		
		// efficient solution O(n)  || constant space
		
		for(int i=1;i<array.length;i++) {
			
			if(array[i]<array[i-1]) {
				return false;
			}
		}
		
		return true;
	}
	
	
	
	
	
	

	public static void main(String[] args) {
		
		int array[] = {4,4,4,4};
		
		
		checkAndReturnIfArrayIsSorted(array);
		
		System.out.println(checkAndReturnIfArrayIsSorted(array));
			
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
