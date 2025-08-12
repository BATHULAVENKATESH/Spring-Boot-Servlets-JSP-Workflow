package com.operators;

public class BitwiseOperator {

	public static void main(String[] args) {

		// & | ^

		// any one false - ans false

		System.out.println(true & true);

		System.out.println(false & true);

		System.out.println(false & false);

		// any one true - ans true

		System.out.println(true & true | false); // BODMAS rule first & then |

		System.out.println(false & true | false); // false

		System.out.println(true | true & false);

		// if both conditions are different then true

		System.out.println(true ^ false);

		System.out.println(false ^ false);

		System.out.println(true ^ true);

		// if one is false then false
		
		System.out.println(true && false);

		System.out.println(false && false);

		System.out.println(true && true);
		
		
		

	}

}
