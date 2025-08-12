package com.ifelsewhile;

import java.util.Scanner;

public class ifelseExamp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter your age : ");
		int age = sc.nextInt();
		// if we have only one statement to execute, whenever the if condition is true
		// we can go without curly braces
		// if we want to executes multiple statements whenever the if condition is true
		// then we need to curly braces.
		System.out.println("Welcome to Matrimonial Site !");
		if (age > 26 && age <= 28) {
			System.out.println("You are eligible for marriage !!");
			System.out.println("Please enter your Salary : ");
			double sal = sc.nextDouble();
			if (sal > 2000000.00) {
				System.out.println("Please enter your height :");
				double height = sc.nextDouble();
				System.out.println("Please enter your weight :");
				double weight = sc.nextDouble();
				if (height > 5.6 && (weight > 60 && weight <= 70)) {
					System.out.println("Herty Congrtualtions, you are eligible !!");
				} else {
					System.out.println("Sorry !! you are short or you too weight  !!");
				}
			} else {
				System.out.println("Can you please enter your property value :");
				double assets = sc.nextDouble();
				if (assets > 30000000) {
					System.out.println(
							"Even though your salry is less, we liked your profile based on property value !!");
					System.out.println("Congrats !!");
				} else {
					System.out.println("Sorry !! You are salary is not good !");
				}
			}
		} else {
			System.out.println("you are not eligible !! Sorry !!");
		}

	}

}
