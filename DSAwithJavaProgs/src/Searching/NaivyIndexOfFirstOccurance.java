package Searching;

public class NaivyIndexOfFirstOccurance {

	static public int firstOccurance(int array[], int x, int n) {
	

	for(int i=0;i<n;i++) {
		
		if(array[i]==x) {
		     return i;
		}
	}
	return -1;
	
	}

	public static void main(String[] args) {
		
		int array[] = {1,1,2,3,4,4,5,5,6};
		
		int x = 4;
		
		int n = array.length;
		
		
		   int index= firstOccurance(array, x, n);
		   
		   System.out.println(index);
		    
		    
		}
	}



