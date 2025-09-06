package com.DataTypes;

public class LongDataType {

	long l; // declaration without value

	long Long = -9223372036854775808L;

	long Long2 = 9223372036854775807l;

	// we cannot do type casting for long because the error is long is out of range

	// range -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807

	public static void main(String[] args) {

		LongDataType t4 = new LongDataType();

		System.out.println("the value" + t4.l);

		System.out.println("the value" + t4.Long);
		
		System.out.println("the value" + t4.Long2);

		
	}

}
