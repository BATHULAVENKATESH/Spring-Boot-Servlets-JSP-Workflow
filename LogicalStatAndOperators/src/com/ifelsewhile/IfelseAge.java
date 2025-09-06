package com.ifelsewhile;

import java.util.Scanner;

public class IfelseAge {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("please enter your age");

		int age = sc.nextInt();

		if (age > 60) {

			System.out.println("you are adult");

		} else if (age > 30) {

			System.out.println("young to adult");

		} else if (age > 13) {

			System.out.println("you are teenage");

		}

		else if (age > 12) {

			System.out.println("you are children");
		}

		else if (age > 6) {

			System.out.println("you are kids");
		}
		else {
			
			System.out.println("invalid age");
		}

	}

}
