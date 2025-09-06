package com.switchStatement;

import java.util.Scanner;

public class SwitchSecond {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter num");

		int num = sc.nextInt();

		String name = " ";

		switch (num) {

		case 18:

			name = "Virat King Kohli";

			System.out.println(name);

		case 7: // if condition is true then from here to below other case statements will execute without break statement

			name = "Thala For a Reason";

			System.out.println(name);

		case 45:

			name = "vadapa sharma";

			System.out.println(name);

		default:
			name = "invalid input";

			System.out.println(name);

		}

		// if we cannot mention break then if input is match with any one of the case
		// the output will be total case values
		
		// if input cannot match with any one case then output will be default value

	}

}
