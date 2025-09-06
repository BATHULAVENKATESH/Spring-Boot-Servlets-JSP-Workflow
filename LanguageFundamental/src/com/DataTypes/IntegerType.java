package com.DataTypes;

public class IntegerType {

	int i1;

	int b1 = -2147483648;
	
	int s1 = -2147483647;
	
	// error  is out of range... means we cannot type caste integer type variable 

	// integer range -2,147,483,648 to 2,147,483,647
	

	public static void main(String[] args) {

		IntegerType t1 = new IntegerType();

		System.out.println(t1.i1);

		System.out.println(t1.b1);
		

	}

}