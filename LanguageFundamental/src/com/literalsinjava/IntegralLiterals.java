package com.literalsinjava;

public class IntegralLiterals {

	public static void main(String[] args) {

		int venky = 1000;

		System.out.println(venky);

		// decimal literals

		int a = 99999;

		System.out.println(a);

//		octal literals (base 8) and prefix is zero 

		int b = 065;

		// int bb= 08; // error integer is out of range ony when octal allowed digits
		// from 0 to 7

		// Hexadecimal values starts prefix with 0X or 0x

		// Hexadecimal allowed digits from 0 to 9 for extra digits a to f or A to F
		// hexadecimal contains base 16
		int ff = 0X45;

		int f = 0x9978987;

		int x = 98;

		int c = 0x34;

		System.out.println(c);

		System.out.print(x);
		System.out.print(f);
		System.out.print(ff);

		byte cc = 05;

		long l = 07;

		long t = 0xfffeeeaaaaeeel;

		System.out.print(t);

		int s = 0x1;

		int m = 0x99;

		int p = 0x100;

	}

}
