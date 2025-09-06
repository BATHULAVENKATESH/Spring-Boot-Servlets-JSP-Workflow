package com.operators;

public class IncrementAndDecrementOperator {

	static int a = 10;

//	System.out.println(a);  // we need to use print statment inside any method only

	public static void main(String[] args) {

		// System.out.println(++a); // first incremented a=11 and then printed value
		// a=10

		// System.out.println(a++); // first printed a=11 , then incremented a=12

		// System.out.println(a); // printed incremented value 12

	//	System.out.println(a++ + ++a + a++); // a++ can be a = 10 and increment by 1 now a= 11, ++a can be 12 and now a=
												// 12 a++ can be a=12 total = 10+12+12 = 44;
		
		
		
	//	System.out.println(a--); // first print and then decrement, prints 10 , decrement by 1 is 9.
		 
	//	System.out.println(--a); // first decrement and then prints , print 8 , now a = 8
		
	//	System.out.println(a); // 
		
		
		System.out.println(a++ - ++a - --a); // 10 - 12 - 11 

	}

}
