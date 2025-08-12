package com.DataTypes;

public class CharDataType {

	char c = 'A';
	// double quotes wont accept because error is string cannot convert character

	char c1 = 65535;

	char c2 = 96;

	// ASCII code start from 65 as value A to Z and a to z

	// character accepting the value up to " 65535 "

	public static void main(String[] args) {

		CharDataType t6 = new CharDataType();

		System.out.println("the value" + t6.c);

		System.out.println("the value" + t6.c1);

		System.out.println("the value" + t6.c2);

	}

}
