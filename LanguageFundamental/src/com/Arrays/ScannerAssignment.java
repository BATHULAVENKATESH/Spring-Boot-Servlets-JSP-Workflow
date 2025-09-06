package com.Arrays;

import java.util.Scanner;

public class ScannerAssignment {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter the size  values:");

		// byte size = sc.nextByte(); // for above 127 Exception in thread "main"
		// java.util.InputMismatchException: Value out of range. Value:"128" Radix:10

		// byte[] array = new byte[size];

		// double size = sc.nextDouble();

		// double[] array = new double[(int) size];

		// short size = sc.nextShort();

		// short[] array = new short[size];

		// long size = sc.nextLong();

		// long[] array = new long[(int) size];

		float size = sc.nextFloat();

		float[] array = new float[(int) size];

		System.out.println("enter the array values:");

		for (float i = 0; i < size; i++) {
			array[(int) i] = sc.nextFloat();
		}
		System.out.println("Representing the values:");

		for (float i = 0; i < size; i++) {

			if (array[(int) i] % 2 == 0) {

				System.out.println(array[(int) i]);
			}

		}
//		byte	nextByte()
//		Scans the next token of the input as a byte.
//		byte	nextByte(int radix)
//		Scans the next token of the input as a byte.

//		double	nextDouble()
//		Scans the next token of the input as a double.
//		float	nextFloat()
//		Scans the next token of the input as a float.

//		short	nextShort()
//		Scans the next token of the input as a short.
//		short	nextShort(int radix)
//		Scans the next token of the input as a short.

//		long	nextLong()
//		Scans the next token of the input as a long.
//		long	nextLong(int radix)
//		Scans the next token of the input as a long.

//		float	nextFloat()
//		Scans the next token of the input as a float.
//		

	}

}
