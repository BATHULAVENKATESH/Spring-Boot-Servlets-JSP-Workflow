package com.StringProblems;

import java.util.Scanner;

public class UpperToLowerViceVersa {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
	    System.out.println("Enter the String");
	
	    String str = sc.nextLine();
	    
	    StringBuilder result = new StringBuilder();
	    
	    for(int i =0;i<str.length();i++) {
	    	
	    	char c = str.charAt(i);
	    	
	    	if(Character.isUpperCase(c)) {
	    		
	    	    result.append(Character.toLowerCase(c));
	    	}
	    	else if(Character.isLowerCase(c)) {
	    		
	    		result.append(Character.toUpperCase(c));
	    	}
	    	else {
	    		result.append(c);
	    	}
	    }
	    
	    System.out.println("This is Venkatesh" +result.toString());
	}

}
