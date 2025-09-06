package com.String;

public class ReverseAllWordsinString {

	static void reverseString(char[] str, int n) {

		int start = 0;

		for (int end = 0; end < n; end++) {

			if (str[end] == ' ') {

				reverse(str, start, end - 1);

				start = end + 1;
			}

		}

		reverse(str, start, n - 1);
		reverse(str, 0, n - 1);
	}

	static void reverse(char[] str, int low, int high) {

		char temp = 0;
		while (low <= high) {
             
			    temp = str[low];  // Temporary variable for swapping
	            str[low] = str[high];
	            str[high] = temp;
	            low++;
	            high--;

		}

	}

	public static void main(String[] args) {

		String s = "Welcome to Gfg";

		char[] str = s.toCharArray();

		int n = str.length;
		
	       reverseString(str,n);	
		
		String s1 = new String(str);
		
		System.out.println(s1);
		
	}

}
