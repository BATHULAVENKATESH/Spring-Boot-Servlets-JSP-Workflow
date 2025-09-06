package com.DataTypes;

public class DoubleDataType {

	double Double;

	double Double1 = -1.7E308D;

	double Double2 = 1.7E300;

	double Double3 = 9l;

	// range -1.7E308D to 1.7E308D
	
	// (d or D) , ( f or F ) , (l or L) is optional

	public static void main(String[] args) {

		DoubleDataType t5 = new DoubleDataType();

		System.out.print("the value" + t5.Double);

		System.out.print("the value" + t5.Double1);

		System.out.print("the value" + t5.Double2);

		System.out.print("the value" + t5.Double3);

	}

}


