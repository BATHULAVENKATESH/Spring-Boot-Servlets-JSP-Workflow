package com.ifelsewhile;

import java.util.Scanner;

public class IfelseMarksandGrades {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter marks");

		int marks = sc.nextInt();

		if (marks > 100 || marks < 0) {

			System.out.println("please enter valid marks");
		}

		else if (marks > 90) {

			System.out.println("Grade is A+" + marks);
		} else if (marks > 80 && marks < 90) {

			System.out.println("Grade is A" + marks);

		} else if (marks > 70 && marks < 80) {
			System.out.println("Grade is B+" + marks);
		} else if (marks > 60 && marks < 70) {

			System.out.println("Grade is B" + marks);
		}

		else if (marks > 50 && marks < 60) {

			System.out.println("Grade is C" + marks);
		}

		else if (marks > 40 && marks < 50) {

			System.out.println("Grade is C+" + marks);
		}

		else if (marks > 26 && marks < 40) {

			System.out.println("Grade is D" + marks);
		}

		else {

			System.out.println("you are failed!! ");
		}

	}

}
