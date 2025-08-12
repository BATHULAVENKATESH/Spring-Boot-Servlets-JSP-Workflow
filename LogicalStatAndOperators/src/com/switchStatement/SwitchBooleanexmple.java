package com.switchStatement;

import java.util.Scanner;

public class SwitchBooleanexmple {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter boolean value");

		boolean bc = sc.nextBoolean();

	/*	if (bc) { // java.util.InputMismatchException// if we enter other datatype than the boolean // if condition accepts boolean
			
			System.out.println("true value printed"); 
		}
		else {
			System.out.println("false value printed");
		}*/


/*		int sum = 0;
		//invocationtarget exception switch case cannot accept boolean value
	   //error Errors occurred during the build.
	   //Errors running builder 'Java Builder' on project 'LogicalStatementsAndOperations'.
	  // boolean constant cannot be casted into int

		switch (bc) {

		case true:

			sum = 10;

			System.out.println(sum);

		}*/

	}

}
