package com.Arrays;

public class InitializationAndDeclarationAtOneplace {

	public static void main(String[] args) {
		
	int[] numbers = {18,24,37,48,59,60,75,88}; //declaration and initialization at one place
    
	
	for(int i = 0; i<numbers.length; i++) {
	
	System.out.println(numbers[i]);
	
	}
		
	String[] i= {"venky", "virat", "vishnu"};
	
	System.out.println(i); //gives us address-  [Ljava.lang.String; @24d46ca6
	

	}

}
