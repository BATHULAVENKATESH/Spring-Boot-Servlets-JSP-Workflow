package com.operators;

public class RelationalOperator {
	
static 	int a=10;
	
static	int b = 12;

	public static void main(String[] args) {
		
		// Relational Operators
		
	//	== , >=, <=, <>,  !=
		
		System.out.println(a == b); // this statement also gives boolean values if it true or false like if condition
		
		System.out.println(a);
		
		System.out.println(a>=b);
		
		System.out.println(a<=b);
		
		System.out.println(a<b);
		
		System.out.println(a>b);
		
		System.out.println(a!=b);
		
		 
		int c = b = a; // which ever the value taking at left varaible then that will assign to right variable and prints in c
		
		
		System.out.println(b=c); // 10 only
		
		System.out.println(b=a); // 10
		
		System.out.println(12); // 12
		

	}

}
