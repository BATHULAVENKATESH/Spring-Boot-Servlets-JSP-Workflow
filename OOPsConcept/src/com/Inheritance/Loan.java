package com.Inheritance;

import java.util.Scanner;

public class Loan {

	Scanner sc = new Scanner(System.in);

	public String getAddress() {

		String address = "";

		sc.nextLine();

		System.out.println("please enter plat no:");

		String FlatNo = sc.nextLine();

		System.out.println("please enter street name:");

		String StreetName = sc.nextLine();

		System.out.println("please enter city");

		String CityName = sc.nextLine();

		System.out.println("please enter pincode");

		long Pincode = sc.nextLong();

		address = "flat number:" + FlatNo + ",Street name:" + StreetName + ",Enter city:" + CityName + ",pincode:"
				+ Pincode;

		return address;

	}

	public float getROI() {
		return 9.5f;
	}

	public int getcibil() {
		int cibil = 0;
		System.out.println("Can you please enter cibil score : ");

		cibil = sc.nextInt();
		return cibil;
	}

	public double getSal() {
		double sal = 0.0;
		System.out.println("Can you please enter your salary : ");
		sal = sc.nextDouble();
		return sal;
	}

}
