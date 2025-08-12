package com.StringProblems;

import java.util.LinkedHashSet;

public class RemoveDuplicates {

	public static void main(String[] args) {

	/*	LinkedHashSet<Character> hashset = new LinkedHashSet<Character>();

		StringBuilder result = new StringBuilder();

		String str = "Programming";

		for (char c : str.toCharArray()) {

			if (hashset.add(c)) {

				result.append(c);
			}
		}

		System.out.println(result); */
		
		//Second way
		
		String str = "Programmin";
		
		String result="";
		
	
		
		for(int i=0;i<str.length();i++) {
			
			boolean fount = false;
			char current = str.charAt(i);
			
			
			for(int j=0;j<result.length();j++) {
				
				     if(result.charAt(j)==current) {
				    	 
				    	 fount = true;
				 
				    	 break;
				     }
				     
				
			}
			
			if(!fount) {
				
				result+=current;
			}
			
			
		}
		
		System.out.println(result);
		
		

	}

}
