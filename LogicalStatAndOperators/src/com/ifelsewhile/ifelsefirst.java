package com.ifelsewhile;

import java.util.Scanner;

public class ifelsefirst {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your  age");

		int age = sc.nextInt();

		if (age > 26 && age <= 28) {

			System.out.println("you are eligible for marriage");

			System.out.println("enter your salary");

			int salary = sc.nextInt();

			if (salary > 200000) {

				System.out.println("you are eligible for marraiage");

				System.out.println("enter your height");

				double height = sc.nextDouble();

				System.out.println("enter your weight");

				double weight = sc.nextDouble();

				if (height < 5 && weight > 70) {

					System.out.println("you are not eligible for marriage");
				}

				else {

					System.out.println("you are eligible for marraige ");
				}
			}

			else {

				System.out.println("you are not eligible for marraige || your salary is less");
			}

		}

	}
}