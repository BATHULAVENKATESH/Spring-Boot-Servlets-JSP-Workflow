package com.String;

final public class TestDemo3 {

	public static void main(String[] args) {

		// along with string wrapper classes also immutable

		// String is a Class in java.lang -> java.lang.object-> java.lang.String

		// String contains object type of string

		/*
		 * java.lang Class String java.lang.Object java.lang.String All Implemented
		 * Interfaces: Serializable, CharSequence, Comparable<String>
		 */

		// how to creating our own immutable class

		// 1) create class with final
		// 2) create variable also final

		// creating string with diff styles;

		String s1 = "venky";

		System.out.println(s1);

		String s2 = new String("venky");

		System.out.println(s2);

		String s3 = new String(s1);

		System.out.println(s3);

		String s4 = s3 + "venky";

		System.out.println(s4);

		int a = 100;

		int b = 200;

		String s5 = "Java";

		System.out.println(a + b + s5); //300java
		
		System.out.println(s5+a+b);// java100200

	}

}
