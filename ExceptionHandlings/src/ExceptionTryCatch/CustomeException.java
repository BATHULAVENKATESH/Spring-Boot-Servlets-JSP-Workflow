package ExceptionTryCatch;

import java.util.Scanner;

public class CustomeException {

	public static void main(String[] args) throws VenkatException {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your AGe");

		
		//Catching custome exception
		try {
			System.out.print("Enter your age: ");
			int age = sc.nextInt();
			m1(age);
			System.out.println("You are eligible.");
			
		} catch (VenkatException e) {
			System.out.println("Caught Custom Exception: " + e.getMessage());
			
		} finally {
			sc.close();
		}

		m2();

	}

	static void m1(int age) throws VenkatException {

		if (age < 16) {

			throw new VenkatException("Nik Ink time undi raa");

		}

		else {

			System.out.println("eligible for it");
		}
	}

	static void m2() {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your it");

		int a = 0;

		throw new NullPointerException();
	}
}
