package com.DataTypes;

import java.math.BigInteger;

public class BigIntegerClass {

	static BigIntegerClass c;

	static BigInteger er = new BigInteger("99999999999984567899843678");

	BigInteger err = new BigInteger("2");

	Integer i = 100;

	int is = i; // Wrapper to Primitive type conversion is called auto un-Boxing

	Long l = 200l;

	Double d;

	Float f;

	Short s;

	Boolean b;

	Byte by;

	int s3 = 500;

	Integer s4 = s3; // primitive to wrapper type conversion is called auto boxing

	public static void main(String[] args) {

		BigIntegerClass bigg = new BigIntegerClass();

//		System.out.println(bigg.i);
//
//		 System.out.print(bigg.er.add(bigg.err));
//
   	System.out.println("the value" + bigg.er);
//
//		System.out.println(bigg.i + bigg.l);
//
//		System.out.println(bigg.d);
//
//		 System.out.print(bigg.s4); 
//		
//		System.out.print(bigg.i+bigg.l);

		// System.out.print(er.doubleValue());

		// System.out.print(er.floatValue());

		// System.out.print(er.hashCode());

		// System.out.print(er.intValue());

		// long a1 = 98643456789087634567898765567834567l;

		// if our value literal is out of range then use BigInteger class

	}

}
